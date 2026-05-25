package com.bleudev.waflla.server.handler.api.admin.whitelist;

import com.bleudev.waflla.server.WafllaServerMain;
import com.bleudev.waflla.server.gson.GsonHelper;
import com.bleudev.waflla.server.gson.obj.api.admin.whitelist.WhitelistJson;
import com.bleudev.waflla.server.handler.SimpleHandler;
import com.bleudev.waflla.server.util.WhitelistHelper;
import com.google.gson.*;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;

public class AdminWhitelistHandler extends SimpleHandler {
    public AdminWhitelistHandler(String endpoint) {
        super(endpoint);
    }

    private boolean passwdCheck(WhitelistJson info) {
        return info.passwd().equals(WafllaServerMain.SECRET_PASSWD);
    }

    private void action(HttpExchange t, String body, int op) throws IOException {
        try {
            WhitelistJson info = GsonHelper.fromJson(body, WhitelistJson.class);
            if (!passwdCheck(info)) {
                respond(t, "Wrong password!", 400);
                return;
            }

            // Get
            if (op == 0) {
                respond(t, WhitelistHelper.get().toString());
                return;
            }

            // Add/remove
            boolean bl;
            if (op == 1) {
                bl = WhitelistHelper.add(info.nickname());
            } else {
                bl = WhitelistHelper.remove(info.nickname());
            }
            if (bl) {
                respond(t, "Success!");
            } else {
                respond(t, "Nothing happened", 400);
            }
        } catch (JsonSyntaxException e) {
            respond(t, "Incorrect body!", 400);
        }
    }

    @Override
    protected void GET(HttpExchange t, String body) throws IOException {
        action(t, body, 0);
    }

    @Override
    protected void POST(HttpExchange t, String body) throws IOException {
        action(t, body, 1);
    }

    @Override
    protected void DELETE(HttpExchange t, String body) throws IOException {
        action(t, body, 2);
    }
}