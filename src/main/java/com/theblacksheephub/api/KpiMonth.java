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
 * @param month Like 2027-03
 */
public record KpiMonth(
        long doubleClosings,
        long commissionClosings,
        long closingsWithoutAmount,
        long assignmentFeesCents,
        long doubleClosingProfitCents,
        long madeCents,
        long spentCents,
        long qualifiedLeads,
        Long costPerQualifiedLeadCents,
        long offers,
        long contracts,
        long closed,
        Long averageAssignmentFeeCents,
        Long averageDoubleClosingProfitCents,
        String month) {}
