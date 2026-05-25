package com.bleudev.waflla.server.handler.api.auth;

import com.bleudev.waflla.server.gson.obj.api.auth.AuthResponse;
import com.bleudev.waflla.server.handler.SimpleHandler;
import com.bleudev.waflla.server.gson.obj.api.auth.AuthRequest;
import com.bleudev.waflla.server.gson.GsonHelper;
import com.bleudev.waflla.server.util.ParkingHelper;
import com.bleudev.waflla.server.util.WhitelistHelper;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;

public class AuthHandler extends SimpleHandler {
        public AuthHandler(String endpoint) {
            super(endpoint);
        }

        @Override
        protected void GET(HttpExchange t, String body) throws IOException {
            AuthRequest authRequest = GsonHelper.fromJson(body, AuthRequest.class);

            if (!WhitelistHelper.in(authRequest.nickname())) {
                respond(t, "You are not whitelisted!", 499); // TODO: Insert correct status code
                return;
            }

            boolean signal = authRequest.signalEverywhere();
            if (!signal) {
                signal = ParkingHelper.onParking(authRequest.x(), authRequest.y(), authRequest.z());
            }
            AuthResponse authResponse = new AuthResponse(signal, false);
            respond(t, GsonHelper.toJson(authResponse));
        }
    }