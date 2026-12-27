// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Values to send. */
public final class BuyLeads extends Body {
    /** The most to buy now */
    public BuyLeads maxLeads(Long maxLeads) {
        put("max_leads", maxLeads);
        return this;
    }
}
