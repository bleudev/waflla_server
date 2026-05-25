package com.bleudev.waflla.server.gson;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

public class GsonHelper {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static String toJson(Object object) {
        return gson.toJson(object);
    }
    public static String toJson(JsonElement jsonElement) {
        return gson.toJson(jsonElement);
    }
    public static <T> T fromJson(String json, Class<T> type) throws JsonSyntaxException {
        return gson.fromJson(json, type);
    }
    public static <T> T fromJson(JsonElement json, Class<T> type) throws JsonSyntaxException {
        return gson.fromJson(json, type);
    }
    public static <T> JsonElement toJsonTree(T src, Class<T> type) {
        Type typeOfSrc = new TypeToken<T>(){}.getType();
        return gson.toJsonTree(src, typeOfSrc);
    }
}
