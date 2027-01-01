package ru.fridorin.translator.service;

import org.junit.Test;
import org.junit.Assume;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Set;

import static org.junit.Assert.*;

public class LocalTranslatorTest {
    @Test public void catalogHasCompleteDirections() {
        assertTrue(LocalTranslator.PAIRS.containsAll(Set.of("enru", "ruen", "enfr", "fren", "envi", "vien", "enja", "enzh")));
        LocalTranslator.CATALOG.forEach((pair, files) -> {
            assertTrue(files.keySet().containsAll(Set.of("model", "lex")));
            assertTrue(files.containsKey("vocab") || files.keySet().containsAll(Set.of("srcvocab", "trgvocab")));
            for (var asset : files.values()) {
                assertTrue(asset.digest().matches("[a-f0-9]{64}"));
                assertTrue(asset.size() > 0 && asset.size() < 64_000_000);
                assertTrue(asset.location(), asset.location().startsWith("main-workspace/") || asset.location().startsWith("main/"));
            }
        });
    }

    @Test public void rejectsCorruptAndTruncatedFiles() {
        var file = new LocalTranslator.Asset(1, "0".repeat(64), "test");
        assertThrows(IOException.class, () -> file.verify(new byte[]{1}));
        assertThrows(IOException.class, () -> file.verify(new byte[0]));
    }

    @Test
    public void realRussianTranslation() throws IOException {
        Assume.assumeNotNull(System.getenv("SBT_BERGAMOT_TEST_DIR"));
        var model = LocalTranslator.load(Path.of(System.getenv("SBT_BERGAMOT_TEST_DIR")), "enru");
        assertEquals("Ваш инвентарь заполнен!", model.translate("Your inventory is full!"));
        String translated = model.translate("You found {0} diamonds!");
        assertNotNull(TranslationService.normalizeProviderTranslation("You found {0} diamonds!", translated));
        assertNull(model.translate("item ".repeat(80)));
    }
}
