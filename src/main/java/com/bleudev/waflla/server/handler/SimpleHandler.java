package com.bleudev.waflla.server.handler;

import com.google.errorprone.annotations.ForOverride;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import static com.bleudev.waflla.server.util.FilesUtil.streamToString;

public class SimpleHandler implements HttpHandler {
    @FunctionalInterface
    private interface MethodHandler {
        void handle(HttpExchange t, String body) throws IOException;
    }

    private final HashMap<String, MethodHandler> handlers = new HashMap<>();
    private final String endpoint;

    protected SimpleHandler(String endpoint) {
        this.endpoint = endpoint;
        addHandler("GET", this::GET);
        addHandler("POST", this::POST);
        addHandler("DELETE", this::DELETE);
    }

    private void addHandler(String method, MethodHandler handler) {
        handlers.put(method, handler);
    }

    @ForOverride
    protected void GET(HttpExchange t, String body) throws IOException {
        respond(t, "Unsupported method", 400);
    }
    @ForOverride
    protected void POST(HttpExchange t, String body) throws IOException {
        respond(t, "Unsupported method", 400);
    }
    @ForOverride
    protected void DELETE(HttpExchange t, String body) throws IOException {
        respond(t, "Unsupported method", 400);
    }

    protected static void respond(HttpExchange t, String response, int code) throws IOException {
        byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
        t.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        t.sendResponseHeaders(code, responseBytes.length);
        try (OutputStream os = t.getResponseBody()) {
            os.write(responseBytes);
        }
    }
    protected static void respond(HttpExchange t, String response) throws IOException {
        respond(t, response, 200);
    }

    protected static String body(HttpExchange t) throws IOException {
        return streamToString(t.getRequestBody());
    }

    @Override
    public void handle(HttpExchange t) throws IOException {
        String method = t.getRequestMethod();
        String body = body(t);
        System.out.printf("[%s] %s \"%s\"%n", method, endpoint, body);
        if (handlers.containsKey(method)) {
            handlers.get(method).handle(t, body);
        }
    }

    public void register(HttpServer server) {
        server.createContext(endpoint, this);
    }
}