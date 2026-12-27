// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class TransactionsListQuery extends Body {
    /** One of: open, closed. */
    public TransactionsListQuery status(String status) {
        put("status", status);
        return this;
    }

    public TransactionsListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public TransactionsListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }
}
