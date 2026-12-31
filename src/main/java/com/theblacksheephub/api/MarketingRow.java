// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param doubleClosings Closed deals the agent bought and resold
 * @param commissionClosings Closings that paid a commission. The amounts are not in the API
 * @param closingsWithoutAmount Closed, and what it made is not known to this app. Never counted as 0
 * @param doubleClosingProfitCents Resale price less buy price and closing costs. Below 0 is a loss
 * @param madeCents Assignment fees plus double-closing profit
 * @param profitCents made_cents less spent_cents. Commissions are not in it
 * @param name The source, channel or campaign, or "Not recorded"
 */
public record MarketingRow(
        long doubleClosings,
        long commissionClosings,
        long closingsWithoutAmount,
        long assignmentFeesCents,
        long doubleClosingProfitCents,
        long madeCents,
        long people,
        long leads,
        long appointments,
        long contracts,
        long closed,
        long spentCents,
        Long costPerLeadCents,
        Long costPerClosingCents,
        long profitCents,
        String name) {}
