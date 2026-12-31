// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param by One of: source, channel, campaign.
 * @param period One of: 30_days, 90_days, 12_months, all_time.
 * @param data Most profit first
 * @param leftOut True when some of the agent's people, deals or spending are not in these numbers: they stay inside the Hub, or the agent kept this app to some pipelines or groups. The Hub's own page can show more
 */
public record MarketingReport(
        String by,
        String period,
        List<MarketingRow> data,
        MarketingNumbers total,
        boolean leftOut,
        String nextCursor) implements Page<MarketingRow> {}
