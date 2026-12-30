package com.theblacksheephub.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;

/** Sends requests and retries them only when that is safe. */
final class Transport {
    static final String VERSION = "1.1.0";
    private static final ObjectMapper JSON = JsonMapper.builder()
            .addModule(new JavaTimeModule())
            .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE)
            .build();

    private final String apiKey;
    private final String baseUrl;
    private final Duration timeout;
    private final int maxRetries;
    private final HttpClient client;

    Transport(String apiKey, String baseUrl, Duration timeout, int maxRetries) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalArgumentException("Pass your API key.");
        }
        this.apiKey = apiKey;
        this.baseUrl = baseUrl.replaceAll("/+$", "");
        this.timeout = timeout;
        this.maxRetries = maxRetries;
        this.client = HttpClient.newBuilder().connectTimeout(timeout)
                .followRedirects(HttpClient.Redirect.NEVER).build();
    }

    static String newKey() {
        return UUID.randomUUID().toString();
    }

    static <T> T read(byte[] text, Class<T> as) {
        try {
            return JSON.readValue(text, as);
        } catch (IOException e) {
            throw new HubException("The Black Sheep Hub sent an answer we could not read.", 0,
                    "server_error", null, null, e);
        }
    }

    <T> T send(String method, String path, Body query, Body body, String key, Class<T> as) {
        byte[] text = send(method, path + asked(query, null), body, key);
        return as == null ? null : read(text, as);
    }

    /** Every row of a paged list, asking for the next page only when it is needed. */
    <T> Iterable<T> pages(String path, Body query, Class<? extends Page<T>> as) {
        return () -> new Iterator<>() {
            private final Queue<T> rows = new ArrayDeque<>();
            private String cursor;
            private boolean done;

            @Override
            public boolean hasNext() {
                while (rows.isEmpty() && !done) {
                    Page<T> page = read(send("GET", path + asked(query, cursor), null, null), as);
                    rows.addAll(page.data());
                    cursor = page.nextCursor();
                    done = cursor == null || cursor.isEmpty();
                }
                return !rows.isEmpty();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return rows.remove();
            }
        };
    }

    private static String asked(Body query, String cursor) {
        Map<String, Object> all = new LinkedHashMap<>(query == null ? Map.of() : query.values);
        if (cursor != null) {
            all.put("cursor", cursor);
        }
        StringBuilder out = new StringBuilder();
        all.forEach((name, value) -> {
            if (value != null) {
                out.append(out.isEmpty() ? '?' : '&').append(name).append('=')
                        .append(URLEncoder.encode(value.toString(), StandardCharsets.UTF_8));
            }
        });
        return out.toString();
    }

    private byte[] send(String method, String path, Body body, String key) {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path)).timeout(timeout)
                .header("Authorization", "Bearer " + apiKey).header("Accept", "application/json")
                .header("User-Agent", "blacksheep-hub-java/" + VERSION);
        if (body == null) {
            request.method(method, HttpRequest.BodyPublishers.noBody());
        } else {
            try {
                request.header("Content-Type", "application/json")
                        .method(method, HttpRequest.BodyPublishers.ofByteArray(JSON.writeValueAsBytes(body.values)));
            } catch (JsonProcessingException e) {
                throw new IllegalArgumentException(e);
            }
        }
        if (key != null) {
            request.header("Idempotency-Key", key);
        }
        boolean repeatable = method.equals("GET") || method.equals("PATCH") || key != null;
        for (int tried = 0; ; tried++) {
            boolean last = tried >= maxRetries;
            long wait = 0;
            try {
                HttpResponse<byte[]> answer = client.send(request.build(), HttpResponse.BodyHandlers.ofByteArray());
                int status = answer.statusCode();
                if (status >= 200 && status < 300) {
                    return answer.body();
                }
                wait = answer.headers().firstValue("Retry-After").filter(w -> w.matches("\\d{1,6}"))
                        .map(Long::parseLong).orElse(0L);
                boolean again = status == 429 || status == 503 || (repeatable && (status == 502 || status == 504));
                if (!again || last || wait > 60) {
                    throw refusal(status, answer);
                }
            } catch (IOException e) {
                if (last || !repeatable) {
                    throw new HubException("Could not reach the Black Sheep Hub.", 0, "connection", null, null, e);
                }
            } catch (InterruptedException e) {
                throw interrupted(e);
            }
            try {
                Thread.sleep(wait > 0 ? wait * 1000 : 500L << tried);
            } catch (InterruptedException e) {
                throw interrupted(e);
            }
        }
    }

    private static HubException interrupted(InterruptedException e) {
        Thread.currentThread().interrupt();
        return new HubException("Stopped while waiting for the Black Sheep Hub.", 0, "connection", null, null, e);
    }

    private static HubException refusal(int status, HttpResponse<byte[]> answer) {
        JsonNode error = null;
        try {
            error = JSON.readTree(answer.body()).get("error");
        } catch (IOException e) {
            // Not ours: a proxy's page.
        }
        String id = text(error, "request_id");
        String message = text(error, "message");
        String code = text(error, "code");
        return new HubException(message == null ? "The Black Sheep Hub answered " + status + "." : message, status,
                code == null ? "server_error" : code, text(error, "field"),
                id == null ? answer.headers().firstValue("X-Request-Id").orElse(null) : id, null);
    }

    private static String text(JsonNode node, String name) {
        return node == null || !node.hasNonNull(name) ? null : node.get(name).asText();
    }
}
