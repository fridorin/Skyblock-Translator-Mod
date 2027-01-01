package ru.fridorin.translator.gui;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import ru.fridorin.translator.config.TranslatorConfigManager;
import ru.fridorin.translator.service.SkyblockDictionary;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

final class DictionaryCheckScreen extends Screen {
    private final Screen parent;
    private String sample = "", translation = "";
    private Button check, save, suggest;

    DictionaryCheckScreen(Screen parent) {
        super(label("test"));
        this.parent = parent;
    }

    private static Component label(String key) {
        return Component.translatable("gui.skyblock_translator.dictionary." + key);
    }

    private EditBox field(String key, String value, int x, int y, int w) {
        var title = label(key);
        addRenderableOnly(new StringWidget(x, y, w, 18, title, font));
        var input = addRenderableWidget(new EditBox(font, x, y + 19, w, 20, title));
        input.setMaxLength(4096);
        input.setValue(value);
        return input;
    }

    private Button button(String key, int x, int y, int w, Runnable action) {
        return addRenderableWidget(Button.builder(label(key), b -> action.run()).bounds(x, y, w, 20).build());
    }

    @Override
    protected void init() {
        int w = Math.min(376, width - 24), x = (width - w) / 2, y = height / 2 - 78;
        var input = field("sample", sample, x, y, w);
        var output = field("translation", translation, x, y + 44, w);
        int half = (w - 6) / 2, right = x + half + 6;
        check = button("check", x, y + 90, half, () -> TranslatorConfigScreen.inspectDictionary(this, sample));
        save = button("save", right, y + 90, half, () -> {
            boolean ok = SkyblockDictionary.addUserTranslation(sample.strip(), translation.strip());
            minecraft.setScreen(new AlertScreen(() -> minecraft.setScreen(this), title, label(ok ? "saved" : "save_failed")));
        });
        suggest = button("suggest", x, y + 115, half, () -> ConfirmLinkScreen.confirmLinkNow(this, proposal()));
        button("back", right, y + 115, half, this::onClose);
        addRenderableOnly(new StringWidget(x, y + 139, w, 18, label("privacy"), font));
        input.setResponder(value -> { sample = value; refresh(); });
        output.setResponder(value -> { translation = value; refresh(); });
        refresh();
        setInitialFocus(input);
    }

    private URI proposal() {
        return proposal(TranslatorConfigManager.getConfig().targetLanguage, sample.strip(), translation.strip());
    }

    static URI proposal(String language, String original, String translated) {
        var entry = new com.google.gson.JsonObject();
        entry.addProperty(original, translated);
        String query = "title=" + URLEncoder.encode("Dictionary suggestion [" + language + "]", StandardCharsets.UTF_8)
                + "&body=" + URLEncoder.encode("    " + entry, StandardCharsets.UTF_8);
        return URI.create("https://github.com/fridorin/Skyblock-Translator-Mod/issues/new?" + query.replace("+", "%20"));
    }

    private void refresh() {
        check.active = !sample.isBlank();
        save.active = check.active && !translation.isBlank() && !sample.strip().regionMatches(true, 0, "r:", 0, 2);
        suggest.active = save.active && !TranslatorConfigManager.getConfig().localOnly && proposal().toString().length() <= 2000;
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
