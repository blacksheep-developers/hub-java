package com.theblacksheephub.api;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.HexFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/** One notice the Hub sent you. */
public record WebhookEvent(String id, String type, OffsetDateTime occurredAt, Data data) {
    private static final Pattern SIGNATURE = Pattern.compile("t=(\\d{1,18}),v1=([0-9a-f]{64})");

    /** What it is about. */
    public record Data(Long id) {}

    /**
     * Check that a webhook came from the Hub, and read it. Notices older than five minutes are refused.
     *
     * @param payload the raw request body, before any JSON parsing
     * @throws HubException when it is not ours
     */
    public static WebhookEvent verify(byte[] payload, String signature, String secret) {
        return verify(payload, signature, secret, Instant.now());
    }

    static WebhookEvent verify(byte[] payload, String signature, String secret, Instant now) {
        Matcher parts = SIGNATURE.matcher(signature == null ? "" : signature.trim());
        if (!parts.matches()) {
            throw bad("The Hub-Signature header is missing or not readable.");
        }
        byte[] want;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            mac.update((parts.group(1) + ".").getBytes(StandardCharsets.UTF_8));
            want = mac.doFinal(payload);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
        if (!MessageDigest.isEqual(want, HexFormat.of().parseHex(parts.group(2)))) {
            throw bad("The signature does not match.");
        }
        Instant sent = Instant.ofEpochSecond(Long.parseLong(parts.group(1)));
        if (Duration.between(sent, now).abs().compareTo(Duration.ofMinutes(5)) > 0) {
            throw bad("The webhook is too old.");
        }
        return Transport.read(payload, WebhookEvent.class);
    }

    private static HubException bad(String why) {
        return new HubException(why, 0, "bad_signature", null, null, null);
    }
}
