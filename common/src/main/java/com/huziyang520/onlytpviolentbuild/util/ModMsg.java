package com.huziyang520.onlytpviolentbuild.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.huziyang520.onlytpviolentbuild.Constants;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class ModMsg {
    private static final String FALLBACK_LANG = "en_us";
    private static final String HARD_FALLBACK = "That command is forbidden!";
    private static final Map<String, Map<String, String>> CACHE = new HashMap<>();

    private ModMsg() {
    }

    public static MutableComponent blocked(ServerPlayer player) {
        String key = Constants.MOD_ID + ".command_blocked";
        return Component.translatableWithFallback(key, fallback(player, key)).withStyle(ChatFormatting.RED);
    }

    private static String fallback(ServerPlayer player, String key) {
        String language = player.clientInformation().language();
        Map<String, String> table = table(language == null || language.isBlank() ? FALLBACK_LANG : language);
        String value = table.get(key);
        if (value == null) {
            value = table(FALLBACK_LANG).get(key);
        }
        return value != null ? stripLegacyColor(value) : HARD_FALLBACK;
    }

    private static Map<String, String> table(String lang) {
        String code = lang.toLowerCase(Locale.ROOT);
        synchronized (CACHE) {
            Map<String, String> cached = CACHE.get(code);
            if (cached != null) {
                return cached;
            }
            Map<String, String> loaded = load(code);
            if (loaded == null) {
                loaded = FALLBACK_LANG.equals(code) ? Map.of() : table(FALLBACK_LANG);
            }
            CACHE.put(code, loaded);
            return loaded;
        }
    }

    private static Map<String, String> load(String lang) {
        String path = "/assets/" + Constants.MOD_ID + "/lang/" + lang + ".json";
        try (InputStream in = ModMsg.class.getResourceAsStream(path)) {
            if (in == null) {
                return null;
            }
            JsonObject root = JsonParser.parseReader(
                    new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
            Map<String, String> map = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
                if (entry.getValue().isJsonPrimitive()) {
                    map.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
            return map;
        } catch (Exception e) {
            Constants.LOG.warn("Failed to read bundled language file {}", path, e);
            return null;
        }
    }

    private static String stripLegacyColor(String value) {
        if (value.indexOf('\u00A7') < 0) {
            return value;
        }
        StringBuilder sb = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '\u00A7' && i + 1 < value.length()) {
                i++;
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
