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

    /** Any of: contact.created, contact.updated, contact.deleted, contact.stage_changed, contact.do_not_contact, text.received, text.sent, email.received, email.sent, note.created, task.created, task.updated, task.completed, task.deleted, deal.created, deal.updated, deal.deleted, appointment.created, appointment.updated, campaign.joined, campaign.completed, campaign.stopped */
    public WebhookCreate events(List<String> events) {
        put("events", events);
        return this;
    }
}
