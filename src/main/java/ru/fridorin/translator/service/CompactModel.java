package ru.fridorin.translator.service;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.*;

/**
 * Single-sentence, greedy CPU inference for the pinned Marian intgemm models.
 * Inputs are digest-verified before parsing. No native libraries or dynamic code.
 */
final class CompactModel {
    private static final int HEADS = 8;
    private static final int MAX_TOKENS = 48;
    private final Map<String, Matrix> matrices = new HashMap<>();
    private final Map<String, float[]> vectors = new HashMap<>();
    private final Map<String, Integer> ids = new HashMap<>();
    private final String[] words;
    private final float[] scores;
    private final Matrix source, target;
    private final int width;
    private final ByteBuffer shortlist;
    private final int layers;
    private int sourceEnd, targetEnd;
    private final BitSet specialTokens = new BitSet();
    private final int[] bytes = new int[256];

    // Marian stores int8 weights in contiguous output rows followed by a quantization multiplier.
    private record Matrix(byte[] data, int offset, int cols, int rows, float scale) {
        float dot(float[] x, int row) {
            int start = offset + row * cols;
            float a = 0, b = 0, c = 0, d = 0;
            for (int i = 0; i < cols; i += 4) {
                a += data[start + i] * x[i];
                b += data[start + i + 1] * x[i + 1];
                c += data[start + i + 2] * x[i + 2];
                d += data[start + i + 3] * x[i + 3];
            }
            return (a + b + c + d) * scale;
        }
    }

    CompactModel(byte[] model, byte[] vocab, byte[] targetVocab, byte[] lex) {
        ByteBuffer buf = ByteBuffer.wrap(model).order(ByteOrder.LITTLE_ENDIAN);
        if (buf.getLong() != 1) throw new IllegalArgumentException("Invalid model format");
        int count = Math.toIntExact(buf.getLong());
        int[] lengths = new int[count], sizes = new int[count], types = new int[count];
        int[] rows = new int[count], cols = new int[count];
        String[] names = new String[count];
        for (int i = 0; i < count; i++) {
            lengths[i] = Math.toIntExact(buf.getLong());
            types[i] = (int) buf.getLong();
            buf.getLong();
            sizes[i] = Math.toIntExact(buf.getLong());
        }
        for (int i = 0; i < count; i++) {
            names[i] = new String(model, buf.position(), lengths[i] - 1, StandardCharsets.US_ASCII);
            buf.position(buf.position() + lengths[i]);
        }
        for (int i = 0; i < count; i++) {
            cols[i] = buf.getInt();
            if (!names[i].startsWith("special:")) rows[i] = buf.getInt();
        }
        int padding = Math.toIntExact(buf.getLong());
        int pos = buf.position() + padding;
        for (int i = 0; i < count; i++) {
            String name = names[i];
            if (types[i] == 0x4101) {
                int n = rows[i], m = cols[i];
                if (name.endsWith("Wemb")) { n = cols[i]; m = rows[i]; }
                matrices.put(name, new Matrix(model, pos, m, n, 1f / buf.getFloat(pos + n * m)));
            } else if (types[i] == 0x404 && !name.endsWith("_QuantMultA")) {
                float[] vector = new float[rows[i]];
                buf.position(pos).asFloatBuffer().get(vector);
                vectors.put(name, vector);
            }
            pos += sizes[i];
        }
        source = matrices.getOrDefault("encoder_Wemb", matrices.get("Wemb"));
        target = matrices.getOrDefault("decoder_Wemb", matrices.get("Wemb"));
        Matrix embeddings = source;
        width = embeddings.cols;
        words = new String[embeddings.rows];
        scores = new float[words.length];
        layers = matrices.containsKey("decoder_l4_rnn_W") ? 4 : 2;
        shortlist = ByteBuffer.wrap(lex).order(ByteOrder.LITTLE_ENDIAN);
        readVocabulary(ByteBuffer.wrap(vocab).order(ByteOrder.LITTLE_ENDIAN), true);
        if (targetVocab != null) {
            specialTokens.clear();
            readVocabulary(ByteBuffer.wrap(targetVocab).order(ByteOrder.LITTLE_ENDIAN), false);
        }
    }

    private static int varint(ByteBuffer b) {
        int n = 0;
        for (int shift = 0; shift < 32; shift += 7) {
            int x = b.get() & 255;
            n |= (x & 127) << shift;
            if (x < 128) return n;
        }
        throw new IllegalArgumentException("Invalid vocabulary");
    }

    // Only the repeated SentencePiece entries are needed for unigram Viterbi decoding.
    private void readVocabulary(ByteBuffer b, boolean input) {
        for (int id = 0; id < words.length; id++) {
            if (b.get() != 10) throw new IllegalArgumentException("Missing piece");
            int size = varint(b), end = b.position() + size;
            if (b.get() != 10) throw new IllegalArgumentException("Missing text");
            int len = varint(b);
            words[id] = new String(b.array(), b.position(), len, StandardCharsets.UTF_8);
            b.position(b.position() + len);
            if (b.get() != 21) throw new IllegalArgumentException("Missing score");
            if (words[id].equals("</s>")) {
                if (input) sourceEnd = id;
                targetEnd = id;
            }
            if (words[id].startsWith("<") && words[id].endsWith(">") && !words[id].startsWith("<0x")) {
                specialTokens.set(id);
            }
            if (!input) { b.position(end); continue; }
            scores[id] = b.getFloat();
            int type = b.position() == end ? 1 : (b.get() == 24 ? varint(b) : 0);
            if (type == 1) ids.put(words[id], id);
            if (type == 6) bytes[Integer.parseInt(words[id].substring(3, 5), 16)] = id;
            b.position(end);
        }
    }

    private int[] tokenize(String raw) {
        String text = "▁" + Normalizer.normalize(raw.strip(), Normalizer.Form.NFKC).replaceAll("\\s+", "▁");
        int n = text.length();
        float[] best = new float[n + 1];
        Arrays.fill(best, Float.NEGATIVE_INFINITY);
        best[0] = 0;
        int[] prev = new int[n + 1], token = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (!Float.isFinite(best[i])) continue;
            char ch = text.charAt(i);
            if (ch < 128 && bytes[ch] != 0 && best[i] - 50 > best[i + 1]) {
                best[i + 1] = best[i] - 50;
                token[i + 1] = bytes[ch];
                prev[i + 1] = i;
            }
            for (int j = i + 1; j <= Math.min(i + 32, n); j++) {
                Integer id = ids.get(text.substring(i, j));
                if (id == null) continue;
                float score = best[i] + scores[id];
                if (score > best[j]) {
                    best[j] = score;
                    token[j] = id;
                    prev[j] = i;
                }
            }
        }
        if (!Float.isFinite(best[n])) return null;
        int[] out = new int[MAX_TOKENS];
        int at = out.length - 1;
        out[at] = sourceEnd;
        for (int i = n; i > 0; i = prev[i]) {
            if (at == 0) return null;
            out[--at] = token[i];
        }
        return Arrays.copyOfRange(out, at, out.length);
    }

    private int[] candidates(int[] input) {
        BitSet set = new BitSet(words.length);
        set.set(0, shortlist.getInt(16));
        int base = 48 + shortlist.getInt(32) * 8;
        for (int id : input) {
            if (source == target) set.set(id);
            int end = shortlist.getInt(56 + id * 8);
            for (int k = shortlist.getInt(48 + id * 8); k < end; k++) set.set(shortlist.getInt(base + k * 4));
        }
        set.andNot(specialTokens);
        set.set(targetEnd);
        return set.stream().toArray();
    }

    private float[] embed(Matrix m, int id, int position) {
        float[] x = new float[width];
        float factor = (float) Math.sqrt(width) * m.scale;
        if (id >= 0) for (int i = 0; i < width; i++) x[i] = m.data[m.offset + id * width + i] * factor;
        int half = width / 2;
        for (int i = 0; i < half; i++) {
            double angle = position * Math.pow(10000, -i / (half - 1.0));
            x[i] += (float) Math.sin(angle);
            x[i + half] += (float) Math.cos(angle);
        }
        return x;
    }

    private float[] project(String prefix, String part, float[] x) {
        Matrix matrix = matrices.get(prefix + "_W" + part);
        float[] bias = vectors.get(prefix + "_b" + part);
        float[] out = new float[matrix.rows];
        for (int i = 0; i < out.length; i++) out[i] = matrix.dot(x, i) + (bias == null ? 0 : bias[i]);
        return out;
    }

    private float[] residual(String prefix, float[] x, float[] y) {
        float[] gain = vectors.get(prefix + "_ln_scale"), bias = vectors.get(prefix + "_ln_bias");
        float mean = 0, variance = 0;
        for (int i = 0; i < width; i++) mean += (y[i] += x[i]);
        mean /= width;
        for (int i = 0; i < width; i++) {
            y[i] -= mean;
            variance += y[i] * y[i];
        }
        float inv = 1f / (float) Math.sqrt(variance / width + 1e-6);
        for (int i = 0; i < width; i++) y[i] = y[i] * inv * gain[i] + bias[i];
        return y;
    }

    private final class Attention {
        final String prefix;
        final float[][] keys, values;

        Attention(String prefix, float[][] memory) {
            this.prefix = prefix;
            keys = new float[memory.length][];
            values = new float[memory.length][];
            for (int i = 0; i < memory.length; i++) {
                keys[i] = project(prefix, "k", memory[i]);
                values[i] = project(prefix, "v", memory[i]);
            }
        }

        float[] apply(float[] x) {
            float[] q = project(prefix, "q", x), out = new float[width], weights = new float[keys.length];
            int dim = width / HEADS;
            for (int h = 0; h < width; h += dim) {
                float max = Float.NEGATIVE_INFINITY, sum = 0;
                for (int j = 0; j < keys.length; j++) {
                    float dot = 0;
                    for (int i = h; i < h + dim; i++) dot += keys[j][i] * q[i];
                    weights[j] = dot / (float) Math.sqrt(dim);
                    max = Math.max(max, weights[j]);
                }
                for (int j = 0; j < weights.length; j++) sum += weights[j] = (float) Math.exp(weights[j] - max);
                for (int j = 0; j < weights.length; j++) {
                    float w = weights[j] / sum;
                    for (int i = h; i < h + dim; i++) out[i] += w * values[j][i];
                }
            }
            return residual(prefix + "_Wo", x, project(prefix, "o", out));
        }
    }

    private float[] feedForward(String layer, float[] x) {
        float[] inner = project(layer + "_ffn", "1", x);
        for (int i = 0; i < inner.length; i++) inner[i] = Math.max(inner[i], 0);
        return residual(layer + "_ffn_ffn", x, project(layer + "_ffn", "2", inner));
    }

    private float[] recurrent(String layer, float[] state, float[] x) {
        float[] gate = project(layer, "f", x), y = project(layer, "", x);
        for (int i = 0; i < width; i++) {
            float forget = 1f / (1f + (float) Math.exp(-gate[i]));
            state[i] = state[i] * forget + y[i] * (1 - forget);
            y[i] = Math.max(0, state[i]);
        }
        return residual(layer + "_ffn", x, y);
    }

    String translate(String text) {
        // Some older SentencePiece vocabularies have no standalone exclamation mark.
        String suffix = "";
        if (text.endsWith("!") && !ids.containsKey("!") && bytes['!'] == 0) {
            suffix = "!";
            text = text.substring(0, text.length() - 1);
        }
        int[] input = tokenize(text);
        if (input == null) return null;
        int[] choices = candidates(input);
        float[][] memory = new float[input.length][];
        for (int i = 0; i < input.length; i++) memory[i] = embed(source, input[i], i);
        for (int l = 1; l <= 6; l++) {
            String name = "encoder_l" + l;
            Attention self = new Attention(name + "_self", memory);
            for (int i = 0; i < input.length; i++) memory[i] = feedForward(name, self.apply(memory[i]));
        }
        Attention[] context = new Attention[layers];
        float[][] state = new float[layers][width];
        for (int i = 0; i < layers; i++) context[i] = new Attention("decoder_l" + (i + 1) + "_context", memory);
        float[] bias = vectors.get("decoder_ff_logit_out_b");
        StringBuilder translated = new StringBuilder();
        int previous = -1;
        for (int step = 0; step < input.length * 2 + 4; step++) {
            float[] x = embed(target, previous, 0);
            for (int i = 0; i < layers; i++) {
                String name = "decoder_l" + (i + 1);
                x = recurrent(name + "_rnn", state[i], x);
                x = feedForward(name, context[i].apply(x));
            }
            float best = Float.NEGATIVE_INFINITY;
            for (int id : choices) {
                float score = target.dot(x, id) + bias[id];
                if (score > best) { best = score; previous = id; }
            }
            if (previous == targetEnd) {
                String result = translated.toString().replace('▁', ' ').strip();
                return result.isEmpty() ? null : result.endsWith(suffix) ? result : result + suffix;
            }
            String word = words[previous];
            if (word.startsWith("<0x") && word.length() == 6) {
                int value = Integer.parseInt(word.substring(3, 5), 16);
                if (value >= 128) return null;
                translated.append((char) value);
            } else translated.append(word);
        }
        return null;
    }
}
