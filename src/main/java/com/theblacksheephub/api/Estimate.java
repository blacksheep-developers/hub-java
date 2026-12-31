// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param basis sales: homes sold or leased nearby. county: the county's value. hud: HUD's fair rent. investor_rule: what a cash investor would pay. sent: your own. One of: sales, county, hud, investor_rule, sent.
 * @param basedOn How many sales or leases, when basis is sales
 */
public record Estimate(
        long cents,
        Long lowCents,
        Long highCents,
        String basis,
        Long basedOn) {}
