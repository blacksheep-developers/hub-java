// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param condition One of: A, B, C, D, F.
 * @param arv Worth fixed up
 * @param asIs Worth today
 * @param rent Rent a month
 * @param bestPlan One of: wholesale, flip, rental, wrap.
 * @param missing What to send for a fuller answer
 * @param notes Words to show a person beside the figures
 */
public record DealAnalysis(
        String address,
        String condition,
        Estimate arv,
        Estimate asIs,
        Estimate rent,
        Repairs repairs,
        String bestPlan,
        List<PlanResult> plans,
        List<String> missing,
        List<String> notes) {}
