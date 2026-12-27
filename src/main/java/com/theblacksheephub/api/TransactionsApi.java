// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The transactions part of the API. */
public final class TransactionsApi {
    private final Transport http;

    TransactionsApi(Transport http) {
        this.http = http;
    }

    /** List the agent's own transactions. Needs `transactions:read`. */
    public TransactionPage list() {
        return list(null);
    }

    /** List the agent's own transactions. Needs `transactions:read`. */
    public TransactionPage list(TransactionsListQuery query) {
        return http.send("GET", "/transactions", query, null, null, TransactionPage.class);
    }

    /** List the agent's own transactions, page after page. Needs `transactions:read`. */
    public Iterable<Transaction> all() {
        return all(null);
    }

    /** List the agent's own transactions, page after page. Needs `transactions:read`. */
    public Iterable<Transaction> all(TransactionsListQuery query) {
        return http.pages("/transactions", query, TransactionPage.class);
    }
}
