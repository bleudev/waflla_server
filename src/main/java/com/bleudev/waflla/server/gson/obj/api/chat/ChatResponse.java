package com.bleudev.waflla.server.gson.obj.api.chat;

import java.util.List;

public record ChatResponse(List<ChatMessage> messages) {
    public record ChatMessage(String nickname, String content, int time) {}
}
