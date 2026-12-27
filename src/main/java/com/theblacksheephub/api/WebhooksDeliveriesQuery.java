// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class WebhooksDeliveriesQuery extends Body {
    public WebhooksDeliveriesQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public WebhooksDeliveriesQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }
}
