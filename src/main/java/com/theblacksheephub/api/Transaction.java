// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/**
 * A record the API returns.
 *
 * @param kind One of: sale, lease, referral, retainer, other.
 * @param status One of: open, closed.
 * @param shared Another agent's file that this agent is also on
 */
public record Transaction(
        long id,
        String address,
        String kind,
        String status,
        LocalDate closedOn,
        boolean shared) {}
