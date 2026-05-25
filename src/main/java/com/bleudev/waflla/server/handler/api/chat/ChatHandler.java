package com.bleudev.waflla.server.handler.api.chat;

import com.bleudev.waflla.server.gson.GsonHelper;
import com.bleudev.waflla.server.gson.obj.api.chat.ChatGetRequest;
import com.bleudev.waflla.server.gson.obj.api.chat.ChatPostRequest;
import com.bleudev.waflla.server.gson.obj.api.chat.ChatResponse;
import com.bleudev.waflla.server.handler.SimpleHandler;
import com.bleudev.waflla.server.util.FilesUtil;
import com.bleudev.waflla.server.util.WhitelistHelper;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

import static com.bleudev.waflla.server.util.FilesUtil.path;

public class ChatHandler extends SimpleHandler {
    public ChatHandler(String endpoint) {
        super(endpoint);
    }

    @Override
    protected void GET(HttpExchange t, String body) throws IOException {
        ChatGetRequest chatGetRequest = GsonHelper.fromJson(body, ChatGetRequest.class);
        if (WhitelistHelper.respondIfNotWhitelisted(chatGetRequest.nickname(), (m, c) -> respond(t, m, c))) {
            return;
        }

        AtomicReference<List<ChatResponse.ChatMessage>> result = new AtomicReference<>();
        FilesUtil.extractAnd("chat.json", arr -> {
            result.set(arr.deepCopy().asList().stream().map(e -> GsonHelper.fromJson(e, ChatResponse.ChatMessage.class)).toList());
            return arr;
        });
        ChatResponse chatResponse = new ChatResponse(result.get());
        respond(t, GsonHelper.toJson(chatResponse));
    }

    @Override
    protected void POST(HttpExchange t, String body) throws IOException {
        ChatPostRequest chatPostRequest = GsonHelper.fromJson(body, ChatPostRequest.class);
        if (WhitelistHelper.respondIfNotWhitelisted(chatPostRequest.nickname(), (m, c) -> respond(t, m, c))) {
            return;
        }
        FilesUtil.extractAnd("chat.json", arr -> {
            arr.add(GsonHelper.toJsonTree(new ChatResponse.ChatMessage(chatPostRequest.nickname(), chatPostRequest.message(), 1225), ChatResponse.ChatMessage.class));
            return arr;
        });
        GET(t, GsonHelper.toJson(new ChatGetRequest(chatPostRequest.nickname())));
    }
}
