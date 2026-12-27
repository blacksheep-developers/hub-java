// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Values to send. */
public final class CampaignAdd extends Body {
    public CampaignAdd contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }
}
