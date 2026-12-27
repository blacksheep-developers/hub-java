// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 */
public record TransactionPage(
        List<Transaction> data,
        String nextCursor) implements Page<Transaction> {}
