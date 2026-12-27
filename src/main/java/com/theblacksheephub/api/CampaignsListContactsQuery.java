// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class CampaignsListContactsQuery extends Body {
    public CampaignsListContactsQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public CampaignsListContactsQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }
}
