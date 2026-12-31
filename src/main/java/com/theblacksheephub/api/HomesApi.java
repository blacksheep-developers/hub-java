// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** The homes part of the API. */
public final class HomesApi {
    private final Transport http;

    HomesApi(Transport http) {
        this.http = http;
    }

    /** Analyze a deal. Needs `analysis:read`. */
    public DealAnalysis analyzeDeal(DealQuestion body) {
        return http.send("POST", "/deal-analysis", null, body, null, DealAnalysis.class);
    }

    /** Look up a county property record. Needs `property:read`. */
    public PropertyRecord getPropertyRecord(RecordQuestion body) {
        return http.send("POST", "/property-record", null, body, null, PropertyRecord.class);
    }
}
