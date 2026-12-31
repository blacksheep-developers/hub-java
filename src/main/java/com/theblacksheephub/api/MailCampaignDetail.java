// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

/**
 * A record the API returns.
 *
 * @param delivered Pieces that reached the mailbox
 * @param deliveredEstimated How many of delivered had no scan, so the date is worked out
 * @param returned Pieces the post office sent back
 * @param responses Owners who opened the piece's link, or answered within 90 days of it
 * @param status One of: draft, active, paused, done, archived.
 * @param leftOut True when some of the agent's people, deals or spending are not in these numbers: they stay inside the Hub, or the agent kept this app to some pipelines or groups. The Hub's own page can show more
 */
public record MailCampaignDetail(
        LocalDate firstMailedOn,
        LocalDate lastMailedOn,
        long sent,
        long delivered,
        long deliveredEstimated,
        long returned,
        long responses,
        long appointments,
        long deals,
        long costCents,
        Long costPerResponseCents,
        Long costPerDealCents,
        long id,
        String name,
        String status,
        OffsetDateTime createdAt,
        OffsetDateTime startedAt,
        boolean leftOut,
        List<MailStep> steps) {}
