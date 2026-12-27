// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** Values to send. */
public final class WebhookCreate extends Body {
    /** An https:// address of yours */
    public WebhookCreate url(String url) {
        put("url", url);
        return this;
    }

    /** Any of: contact.created, contact.updated, contact.deleted, task.created, task.updated, task.completed, task.deleted, deal.created, deal.updated, deal.deleted, appointment.created, appointment.updated */
    public WebhookCreate events(List<String> events) {
        put("events", events);
        return this;
    }
}
