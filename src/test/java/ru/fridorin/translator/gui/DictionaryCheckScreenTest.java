package ru.fridorin.translator.gui;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

public class DictionaryCheckScreenTest {
    @Test
    public void proposalCannotInjectIssueParameters() {
        var uri = DictionaryCheckScreen.proposal("ru", "Hello &labels=test#fragment", "Привет + мир");
        assertEquals("https", uri.getScheme());
        assertEquals("github.com", uri.getHost());
        assertEquals("/fridorin/Skyblock-Translator-Mod/issues/new", uri.getPath());
        assertNull(uri.getFragment());
        String[] params = uri.getRawQuery().split("&");
        assertEquals(2, params.length);
        assertTrue(params[0].startsWith("title="));
        assertTrue(params[1].startsWith("body="));
        String body = URLDecoder.decode(params[1].substring(5), StandardCharsets.UTF_8);
        var entry = com.google.gson.JsonParser.parseString(body).getAsJsonObject();
        assertEquals("Привет + мир", entry.get("Hello &labels=test#fragment").getAsString());
    }
}
