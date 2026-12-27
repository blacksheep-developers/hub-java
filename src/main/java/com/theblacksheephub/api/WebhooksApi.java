// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The webhooks part of the API. */
public final class WebhooksApi {
    private final Transport http;

    WebhooksApi(Transport http) {
        this.http = http;
    }

    /** List webhooks. Needs `webhooks:manage`. */
    public WebhookList list() {
        return http.send("GET", "/webhooks", null, null, null, WebhookList.class);
    }

    /** Add a webhook. Needs `webhooks:manage`. */
    public NewWebhook create(WebhookCreate body) {
        return http.send("POST", "/webhooks", null, body, null, NewWebhook.class);
    }

    /** Remove a webhook. Needs `webhooks:manage`. */
    public void delete(long webhookId) {
        http.send("DELETE", "/webhooks/" + webhookId, null, null, null, null);
    }

    /** Turn a webhook back on. Needs `webhooks:manage`. */
    public Webhook enable(long webhookId) {
        return http.send("POST", "/webhooks/" + webhookId + "/enable", null, null, null, Webhook.class);
    }

    /** Send a test notice. Needs `webhooks:manage`. */
    public Ping test(long webhookId) {
        return test(webhookId, Transport.newKey());
    }

    /** Send a test notice. Needs `webhooks:manage`. */
    public Ping test(long webhookId, String idempotencyKey) {
        return http.send("POST", "/webhooks/" + webhookId + "/test", null, null, idempotencyKey, Ping.class);
    }

    /** See what was sent and what you answered. Needs `webhooks:manage`. */
    public DeliveryPage deliveries(long webhookId) {
        return deliveries(webhookId, null);
    }

    /** See what was sent and what you answered. Needs `webhooks:manage`. */
    public DeliveryPage deliveries(long webhookId, WebhooksDeliveriesQuery query) {
        return http.send("GET", "/webhooks/" + webhookId + "/deliveries", query, null, null, DeliveryPage.class);
    }

    /** See what was sent and what you answered, page after page. Needs `webhooks:manage`. */
    public Iterable<Delivery> deliveriesAll(long webhookId) {
        return deliveriesAll(webhookId, null);
    }

    /** See what was sent and what you answered, page after page. Needs `webhooks:manage`. */
    public Iterable<Delivery> deliveriesAll(long webhookId, WebhooksDeliveriesQuery query) {
        return http.pages("/webhooks/" + webhookId + "/deliveries", query, DeliveryPage.class);
    }
}
