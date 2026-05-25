package com.bleudev.waflla.server.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class WhitelistHelper {
    private static boolean cache = false;
    private static List<String> cachedWhitelist = null;
    public static List<String> get() throws IOException {
        if (cache) {
            return cachedWhitelist;
        }

        AtomicReference<List<String>> result = new AtomicReference<>();
        FilesUtil.extractAnd("whitelist.json", arr -> {
            result.set(arr.deepCopy().asList().stream().map(JsonElement::getAsString).toList());
            return arr;
        });
        cache = true;
        cachedWhitelist = result.get();
        return cachedWhitelist;
    }
    public static boolean in(String nickname) throws IOException {
        return get().contains(nickname);
    }
    public static boolean add(String nickname) throws IOException {
        cache = false;
        cachedWhitelist = null;
        AtomicBoolean result = new AtomicBoolean(false);
        FilesUtil.extractAnd("whitelist.json", arr -> {
            JsonPrimitive primitive = new JsonPrimitive(nickname);
            if (!arr.contains(primitive)) {
                result.set(true);
                arr.add(primitive);
            }
            return arr;
        });
        return result.get();
    }
    public static boolean remove(String nickname) throws IOException {
        cache = false;
        cachedWhitelist = null;
        AtomicBoolean result = new AtomicBoolean(false);
        FilesUtil.extractAnd("whitelist.json", arr -> {
            JsonPrimitive primitive = new JsonPrimitive(nickname);
            result.set(arr.remove(primitive));
            return arr;
        });
        return result.get();
    }

    @FunctionalInterface
    public interface Responder {
        void respond(String message, int code) throws IOException;
    }

    public static boolean respondIfNotWhitelisted(String nickname, Responder responder) throws IOException {
        if (!in(nickname)) {
            responder.respond("You are not whitelisted!", 499); // TODO: Correct status code
            return true;
        }
        return false;
    }
}
