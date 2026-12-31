// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class ReportsKpisQuery extends Body {
    /** A month, like 2027-03 */
    public ReportsKpisQuery fromMonth(String fromMonth) {
        put("from_month", fromMonth);
        return this;
    }

    /** A month, like 2027-03 */
    public ReportsKpisQuery toMonth(String toMonth) {
        put("to_month", toMonth);
        return this;
    }

    public ReportsKpisQuery source(String source) {
        put("source", source);
        return this;
    }
}
