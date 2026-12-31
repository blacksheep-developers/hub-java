// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class ReportsMarketingQuery extends Body {
    /** One of: source, channel, campaign. */
    public ReportsMarketingQuery by(String by) {
        put("by", by);
        return this;
    }

    /** When the people were added. One of: 30_days, 90_days, 12_months, all_time. */
    public ReportsMarketingQuery period(String period) {
        put("period", period);
        return this;
    }
}
