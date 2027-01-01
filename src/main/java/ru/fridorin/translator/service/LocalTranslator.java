package ru.fridorin.translator.service;

import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import ru.fridorin.translator.config.TranslatorConfigManager;
import ru.fridorin.translator.util.AtomicFiles;
import ru.fridorin.translator.util.BoundedHttpBody;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.*;
import java.security.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

import static ru.fridorin.translator.service.TranslationService.FailureCategory;
import static ru.fridorin.translator.service.TranslationService.ProviderFailure;

/** Downloads only pinned data. Inference is serialized, bounded and never runs on the render thread. */
public final class LocalTranslator {
    record Asset(int size, String digest, String location) {
        byte[] verify(byte[] bytes) throws IOException {
            try {
                if (bytes.length == size && HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256")
                        .digest(bytes)).equals(digest)) return bytes;
                throw new IOException("Model integrity check failed");
            } catch (NoSuchAlgorithmException impossible) {
                throw new AssertionError(impossible);
            }
        }

        byte[] read(Path dir) throws IOException {
            Path path = dir.resolve(digest);
            if (!Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS) || Files.size(path) != size) throw new IOException();
            try (var in = Files.newInputStream(path, LinkOption.NOFOLLOW_LINKS)) {
                return verify(in.readNBytes(size));
            }
        }

        void install(Path dir) throws IOException, InterruptedException {
            try { read(dir); return; } catch (IOException missing) { /* Fetch or repair. */ }
            var request = HttpRequest.newBuilder(URI.create("https://firefox-settings-attachments.cdn.mozilla.net/" + location))
                    .timeout(Duration.ofSeconds(100)).GET().build();
            if (blocked()) throw new InterruptedException();
            var response = TranslationService.HTTP_CLIENT.send(request, BoundedHttpBody.ofBytes(size));
            if (response.statusCode() != 200 || blocked()) throw new IOException();
            byte[] data = verify(response.body());
            Path temp = Files.createTempFile(dir, "model-", ".part");
            try {
                Files.write(temp, data);
                Files.move(temp, dir.resolve(digest), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } finally { Files.deleteIfExists(temp); }
        }
    }

    private static Map<String, Map<String, Asset>> catalog() {
        Map<String, Map<String, Asset>> result = new LinkedHashMap<>();
        try (var in = LocalTranslator.class.getResourceAsStream("/assets/skyblock_translator/bergamot.json")) {
            var json = JsonParser.parseString(AtomicFiles.readUtf8(in, 128 * 1024)).getAsJsonObject();
            for (var entry : json.entrySet()) {
                Map<String, Asset> files = new LinkedHashMap<>();
                for (String part : entry.getValue().getAsJsonObject().keySet()) {
                    var item = entry.getValue().getAsJsonObject().getAsJsonArray(part);
                    files.put(part, new Asset(item.get(0).getAsInt(), item.get(1).getAsString(), item.get(2).getAsString()));
                }
                result.put(entry.getKey(), Map.copyOf(files));
            }
            return Map.copyOf(result);
        } catch (IOException e) { throw new ExceptionInInitializerError(e); }
    }

    static final Map<String, Map<String, Asset>> CATALOG = catalog();
    public static final Set<String> PAIRS = CATALOG.keySet();
    private static final ThreadFactory THREADS = Thread.ofPlatform().daemon().priority(Thread.MIN_PRIORITY)
            .name("SkyBlock-local-", 1).factory();
    private static final ThreadPoolExecutor QUEUE = new ThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(4), THREADS);
    private static final ScheduledThreadPoolExecutor TIMER = new ScheduledThreadPoolExecutor(1, THREADS);
    private static final AtomicBoolean INSTALLING = new AtomicBoolean();
    private static final ConcurrentMap<String, Long> retryAt = new ConcurrentHashMap<>();
    private static volatile Thread installer;
    private static volatile boolean closed;
    private record Loaded(String pair, CompactModel model) {}
    private static final java.util.concurrent.atomic.AtomicReference<Loaded> current = new java.util.concurrent.atomic.AtomicReference<>();
    private static ScheduledFuture<?> idle;
    private static long nextStart;

    static { TIMER.setRemoveOnCancelPolicy(true); QUEUE.allowCoreThreadTimeOut(true); }

    private LocalTranslator() {}

    public static String downloadMB(String pair) {
        int bytes = CATALOG.get(pair).values().stream().mapToInt(Asset::size).sum();
        return String.format(Locale.ROOT, "%.2f", Math.ceil(bytes / 10000.0) / 100);
    }

    private static Path directory() {
        return FabricLoader.getInstance().getConfigDir().resolve("skyblock_translator/bergamot");
    }

    private static boolean blocked() {
        return closed || Thread.currentThread().isInterrupted() || TranslatorConfigManager.getConfig().localOnly;
    }

    public static CompletableFuture<FailureCategory> install(String pair) {
        if (!PAIRS.contains(pair)) return CompletableFuture.completedFuture(FailureCategory.PAIR_UNSUPPORTED);
        if (blocked()) return CompletableFuture.completedFuture(FailureCategory.LOCAL_ONLY);
        if (!INSTALLING.compareAndSet(false, true)) return CompletableFuture.completedFuture(FailureCategory.BUSY);
        return CompletableFuture.supplyAsync(() -> {
            installer = Thread.currentThread();
            try {
                Path dir = Files.createDirectories(directory());
                for (Asset file : CATALOG.get(pair).values()) file.install(dir);
                retryAt.remove(pair);
                return FailureCategory.NONE;
            } catch (InterruptedException cancelled) {
                return FailureCategory.LOCAL_ONLY;
            } catch (IOException | RuntimeException error) {
                return FailureCategory.INSTALL_FAILED;
            } finally {
                installer = null;
                INSTALLING.set(false);
            }
        }, command -> THREADS.newThread(command).start());
    }

    public static void cancelInstallation() {
        Thread active = installer;
        if (active != null) active.interrupt();
    }

    static CompactModel load(Path dir, String pair) throws IOException {
        var files = CATALOG.get(pair);
        Asset vocab = files.getOrDefault("vocab", files.get("srcvocab"));
        Asset target = files.get("trgvocab");
        return new CompactModel(files.get("model").read(dir), vocab.read(dir),
                target == null ? null : target.read(dir), files.get("lex").read(dir));
    }

    static CompletableFuture<String> translate(String pair, String text) {
        if (!PAIRS.contains(pair)) return CompletableFuture.failedFuture(
                new ProviderFailure("Unsupported language pair", FailureCategory.PAIR_UNSUPPORTED));
        if (text.length() > 320 || text.isBlank() || text.contains("\n") || text.contains("\r")) {
            return CompletableFuture.completedFuture(text);
        }
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(3);
        try {
            return CompletableFuture.supplyAsync(() -> {
                try {
                    // Rest at least as long as the preceding computation to leave CPU time for the game.
                    TimeUnit.NANOSECONDS.sleep(nextStart - System.nanoTime());
                    long start = System.nanoTime();
                    if (closed || start > deadline) throw new ProviderFailure("Queue expired", FailureCategory.BUSY);
                    Loaded loaded = current.get();
                    if (loaded == null || !loaded.pair.equals(pair)) {
                        if (retryAt.containsKey(pair) && retryAt.getOrDefault(pair, start) > start)
                            throw new ProviderFailure("Check the installed model", FailureCategory.MODEL_MISSING);
                        loaded = new Loaded(pair, load(directory(), pair));
                        current.set(loaded);
                    }
                    if (idle != null) idle.cancel(false);
                    Loaded target = loaded;
                    idle = TIMER.schedule(() -> current.compareAndSet(target, null), 45, TimeUnit.SECONDS);
                    String result = loaded.model.translate(text);
                    long end = System.nanoTime();
                    nextStart = end + Math.max(end - start, TimeUnit.MILLISECONDS.toNanos(50));
                    return result == null ? text : result;
                } catch (IOException error) {
                    retryAt.put(pair, System.nanoTime() + TimeUnit.SECONDS.toNanos(15));
                    throw new ProviderFailure("Local model missing or corrupt", FailureCategory.MODEL_MISSING);
                } catch (InterruptedException stopped) {
                    throw new ProviderFailure("Translation interrupted", FailureCategory.BUSY);
                }
            }, QUEUE);
        } catch (RejectedExecutionException full) {
            return CompletableFuture.failedFuture(new ProviderFailure("Queue full", FailureCategory.BUSY));
        }
    }

    static void shutdown() {
        closed = true;
        cancelInstallation();
        current.set(null);
        QUEUE.shutdown();
        TIMER.shutdownNow();
    }
}
