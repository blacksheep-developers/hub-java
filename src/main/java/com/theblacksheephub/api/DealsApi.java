// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The deals part of the API. */
public final class DealsApi {
    private final Transport http;

    DealsApi(Transport http) {
        this.http = http;
    }

    /** List deals. Needs `deals:read`. */
    public DealPage list() {
        return list(null);
    }

    /** List deals. Needs `deals:read`. */
    public DealPage list(DealsListQuery query) {
        return http.send("GET", "/deals", query, null, null, DealPage.class);
    }

    /** List deals, page after page. Needs `deals:read`. */
    public Iterable<Deal> all() {
        return all(null);
    }

    /** List deals, page after page. Needs `deals:read`. */
    public Iterable<Deal> all(DealsListQuery query) {
        return http.pages("/deals", query, DealPage.class);
    }

    /** Add a deal. Needs `deals:write`. */
    public Deal create(DealCreate body) {
        return create(body, Transport.newKey());
    }

    /** Add a deal. Needs `deals:write`. */
    public Deal create(DealCreate body, String idempotencyKey) {
        return http.send("POST", "/deals", null, body, idempotencyKey, Deal.class);
    }

    /** Get a deal. Needs `deals:read`. */
    public Deal get(long dealId) {
        return http.send("GET", "/deals/" + dealId, null, null, null, Deal.class);
    }

    /** Change or move a deal. Needs `deals:write`. */
    public Deal update(long dealId, DealUpdate body) {
        return http.send("PATCH", "/deals/" + dealId, null, body, null, Deal.class);
    }

    /** Remove a deal. Needs `deals:write`. */
    public void delete(long dealId) {
        http.send("DELETE", "/deals/" + dealId, null, null, null, null);
    }
}
