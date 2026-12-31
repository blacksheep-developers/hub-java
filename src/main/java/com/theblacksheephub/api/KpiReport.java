// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param months Oldest first
 * @param sources What source can be
 * @param leftOut True when some of the agent's people, deals or spending are not in these numbers: they stay inside the Hub, or the agent kept this app to some pipelines or groups. The Hub's own page can show more
 */
public record KpiReport(
        String fromMonth,
        String toMonth,
        String source,
        List<KpiMonth> months,
        KpiNumbers total,
        List<String> sources,
        boolean leftOut) {}
