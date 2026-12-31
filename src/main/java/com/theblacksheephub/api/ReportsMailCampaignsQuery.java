// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class ReportsMailCampaignsQuery extends Body {
    public ReportsMailCampaignsQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public ReportsMailCampaignsQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    /** One of: draft, active, paused, done, archived. */
    public ReportsMailCampaignsQuery status(String status) {
        put("status", status);
        return this;
    }
}
