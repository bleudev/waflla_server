package com.bleudev.waflla.server.util;

import com.bleudev.waflla.server.WafllaServerMain;
import com.bleudev.waflla.server.gson.GsonHelper;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.function.Function;

public class FilesUtil {
    public static String streamToString(InputStream stream) throws IOException {
        var bytes = stream.readAllBytes();
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public static String file(String path) throws IOException {
        try (InputStream stream = WafllaServerMain.class.getResourceAsStream(path)) {
            return stream == null ? null : streamToString(stream);
        }
    }

    public static Path path(String path) {
        return Paths.get(Objects.requireNonNull(WafllaServerMain.class.getResource("/")).getPath()).resolve(path);
    }

    public static void extractAnd(String stringPath, Function<JsonArray, JsonArray> action) throws IOException {
        Path path = path(stringPath);
        if (!Files.exists(path)) Files.createFile(path);
        String s = Files.readString(path);
        if (s.isEmpty()) s = "[]";
        JsonArray array = JsonParser.parseString(s).getAsJsonArray();
        JsonArray newArray = action.apply(array.deepCopy());
        if (!newArray.equals(array)) {
            Files.writeString(path, GsonHelper.toJson(array));
        }
    }
}
