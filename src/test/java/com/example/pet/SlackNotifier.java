package com.example.pet;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class SlackNotifier {
    public static void send(String webhook, String text) {
        if (webhook == null || webhook.isBlank()) return;
        try {
            HttpURLConnection conn = (HttpURLConnection) new URL(webhook).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            String payload = "{\"text\":" + quote(text) + "}";
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes(StandardCharsets.UTF_8));
            }
            int code = conn.getResponseCode();
            System.out.println("Slack response code: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private static String quote(String s) { return "\"" + s.replace("\"","\\\"") + "\""; }
}
