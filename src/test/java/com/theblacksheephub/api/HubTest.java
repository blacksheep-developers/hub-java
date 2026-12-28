package com.theblacksheephub.api;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Objects;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import samples.Examples;
import samples.Samples;

public final class HubTest {
    private static final String BODY =
            "{\"id\":\"evt_1\",\"type\":\"contact.created\",\"occurred_at\":\"2027-03-04T15:30:00Z\",\"data\":{\"id\":7}}";

    private HubTest() {}

    private static BlackSheepHub client(String key) {
        return new BlackSheepHub(key, System.getenv("HUB_TEST_URL"), Duration.ofSeconds(30), 2);
    }

    private static void same(Object want, Object got) {
        if (!Objects.equals(want, got)) {
            throw new AssertionError("wanted " + want + ", got " + got);
        }
    }

    private static HubException refused(Runnable call) {
        try {
            call.run();
        } catch (HubException e) {
            return e;
        }
        throw new AssertionError("it was not refused");
    }

    private static String sign(Instant at) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec("whsec".getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] sum = mac.doFinal((at.getEpochSecond() + "." + BODY).getBytes(StandardCharsets.UTF_8));
        return "t=" + at.getEpochSecond() + ",v1=" + HexFormat.of().formatHex(sum);
    }

    public static void main(String[] args) throws Exception {
        BlackSheepHub hub = client("bsk_test_full");
        Every.call(hub);
        Every.call(client("bsk_test_empty"));

        Samples.connect();
        Examples.run(hub);
        Samples.read(hub);
        Samples.write(hub);
        Samples.errors(hub);
        Samples.buy(hub);

        List<Long> ids = new ArrayList<>();
        for (Contact contact : hub.contacts.all(new ContactsListQuery().limit(2L))) {
            ids.add(contact.id());
        }
        same(List.of(1L, 2L, 3L, 4L, 5L), ids);

        Contact made = hub.contacts.create(new ContactCreate().firstName("Zoë").email(null));
        same("Zoë", made.firstName());
        same(null, made.email());
        same(false, made.phone() == null);
        same(null, hub.contacts.update(3, new ContactUpdate().phone(null)).phone());

        HubException error = refused(() -> hub.contacts.get(404));
        same(List.of(404, "not_found", "contact_id", "req_mock"),
                List.of(error.status(), error.code(), error.field(), error.requestId()));
        same("unauthenticated", refused(() -> client("wrong").contacts.get(7)).code());

        same(true, hub.contacts.get(429).id() > 0);
        same("Flaky", hub.contacts.create(new ContactCreate().firstName("Flaky")).firstName());
        same("try 1", refused(() -> hub.contacts.delete(502)).getMessage());

        BlackSheepHub away = new BlackSheepHub("bsk_test_x", "http://127.0.0.1:1", Duration.ofSeconds(5), 0);
        error = refused(() -> away.contacts.get(7));
        same("connection", error.code());
        same(0, error.status());

        byte[] body = BODY.getBytes(StandardCharsets.UTF_8);
        String good = sign(Instant.now());
        Samples.webhook(body, good, "whsec");
        same(7L, WebhookEvent.verify(body, good, "whsec").data().id());
        String old = sign(Instant.now().minusSeconds(600));
        byte[] changed = (BODY + " ").getBytes(StandardCharsets.UTF_8);
        same("bad_signature", refused(() -> WebhookEvent.verify(changed, good, "whsec")).code());
        same("bad_signature", refused(() -> WebhookEvent.verify(body, old, "whsec")).code());
        same("bad_signature", refused(() -> WebhookEvent.verify(body, "", "whsec")).code());

        System.out.println("all good");
    }
}
