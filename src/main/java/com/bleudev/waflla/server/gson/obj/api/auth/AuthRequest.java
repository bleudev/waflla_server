package com.bleudev.waflla.server.gson.obj.api.auth;

public record AuthRequest(String nickname, double x, double y, double z, boolean signalEverywhere) {
}
