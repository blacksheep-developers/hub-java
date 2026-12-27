// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param alreadyYours Found, but already in the agent's contacts: free
 * @param stoppedBecause One of: no_more_leads, wallet_empty.
 */
public record Purchase(
        long listId,
        long requested,
        long bought,
        long alreadyYours,
        long priceCents,
        long costCents,
        List<Long> contactIds,
        String stoppedBecause) {}
