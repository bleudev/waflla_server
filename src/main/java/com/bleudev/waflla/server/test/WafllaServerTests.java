package com.bleudev.waflla.server.test;

import com.bleudev.waflla.server.gson.obj.api.admin.whitelist.WhitelistJson;
import com.bleudev.waflla.server.gson.GsonHelper;
import com.bleudev.waflla.server.gson.obj.api.chat.ChatGetRequest;
import com.bleudev.waflla.server.gson.obj.api.chat.ChatPostRequest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class WafllaServerTests {
    public static void main() throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        String com = scanner.nextLine();
        try (HttpClient client = HttpClient.newHttpClient()) {
            while (!com.equals("q")) {
                HttpRequest request = switch (com) {
                    case "wlg" -> {
                        String body = GsonHelper.toJson(new WhitelistJson("unused", "vanya123"));
                        yield HttpRequest.newBuilder()
                            .uri(URI.create("http://127.0.0.1:8000/api/admin/whitelist"))
                            .method("GET", HttpRequest.BodyPublishers.ofString(body)).build();
                    }
                    case "wla" -> {
                        String body = GsonHelper.toJson(new WhitelistJson("bleugame", "vanya123"));
                        yield HttpRequest.newBuilder()
                            .uri(URI.create("http://127.0.0.1:8000/api/admin/whitelist"))
                            .POST(HttpRequest.BodyPublishers.ofString(body)).build();
                    }
                    case "wld" -> {
                        String body = GsonHelper.toJson(new WhitelistJson("bleugame", "vanya123"));
                        yield HttpRequest.newBuilder()
                            .uri(URI.create("http://127.0.0.1:8000/api/admin/whitelist"))
                            .method("DELETE", HttpRequest.BodyPublishers.ofString(body)).build();
                    }
                    default -> {
                        String nickname = null;
                        String msg = null;
                        if (com.startsWith("chatg ")) {
                            nickname = com.substring(6);
                        }
                        else if (com.startsWith("chat ")) {
                            var sp = com.split(" ", 3);
                            nickname = sp[1];
                            msg = sp[2];
                        }

                        if (msg != null) {
                            String body = GsonHelper.toJson(new ChatPostRequest(nickname, msg));
                            yield HttpRequest.newBuilder()
                                    .uri(URI.create("http://127.0.0.1:8000/api/chat"))
                                    .POST(HttpRequest.BodyPublishers.ofString(body)).build();
                        } else {
                            String body = GsonHelper.toJson(new ChatGetRequest(nickname));
                            yield HttpRequest.newBuilder()
                                    .uri(URI.create("http://127.0.0.1:8000/api/chat"))
                                    .method("GET", HttpRequest.BodyPublishers.ofString(body)).build();
                        }
                    }
                };
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                System.out.printf("(%s) [%s %s] %s%n", response.statusCode(), request.method(), request.uri().getPath(), response.body());

                com = scanner.nextLine();
            }
        }
    }
}
