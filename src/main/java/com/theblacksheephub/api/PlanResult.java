// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param plan One of: wholesale, flip, rental, wrap.
 * @param grade Against the agent's own targets. One of: A, B, C, D, F.
 * @param profitCents After every cost, over the whole plan: for a rental, the years it is kept
 * @param monthlyCents Cash each month, for a rental or a wrap
 * @param cashOnCashPct A year's cash on the cash left in
 * @param months How long the plan runs
 * @param maxPriceCents The most to pay and still meet the agent's targets
 * @param whyNot What is missing, when there is no result
 */
public record PlanResult(
        String plan,
        String grade,
        Long profitCents,
        Long monthlyCents,
        Long cashNeededCents,
        Double cashOnCashPct,
        Long months,
        Long maxPriceCents,
        String whyNot) {}
