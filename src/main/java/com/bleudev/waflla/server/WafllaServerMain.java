package com.bleudev.waflla.server;

import com.bleudev.waflla.server.handler.api.admin.whitelist.AdminWhitelistHandler;
import com.bleudev.waflla.server.handler.api.auth.AuthHandler;
import com.bleudev.waflla.server.handler.api.chat.ChatHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.*;

public class WafllaServerMain {
    public static String SECRET_PASSWD = "waflla_top";

    public static void main(String[] _args) throws IOException {
        List<String> args = Arrays.asList(_args);
        // Port
        int pkIndex = args.indexOf("-p");
        int pvIndex = args.size() > pkIndex + 1 ? pkIndex + 1 : -1;
        int port = (pkIndex == -1 || pvIndex == -1) ? 8000 : Integer.parseInt(args.get(pvIndex));
        // Secret passwd
        int pwdkIndex = args.indexOf("-pwd");
        int pwdvIndex = args.size() > pwdkIndex + 1 ? pwdkIndex + 1 : -1;
        if (pwdkIndex != -1 && pwdvIndex != -1) SECRET_PASSWD = args.get(pwdvIndex);

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        new AuthHandler("/api/auth").register(server);
        new AdminWhitelistHandler("/api/admin/whitelist").register(server);
        new ChatHandler("/api/chat").register(server);

        server.setExecutor(null);
        server.start();
        System.out.printf("Server was started on %s port with \"%s\" secret password%n", port, SECRET_PASSWD);
    }
}
