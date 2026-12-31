// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/**
 * A record the API returns.
 *
 * @param delivered Pieces that reached the mailbox
 * @param deliveredEstimated How many of delivered had no scan, so the date is worked out
 * @param returned Pieces the post office sent back
 * @param responses Owners who opened the piece's link, or answered within 90 days of it
 * @param step 1 is the first piece
 * @param delayDays Days after the piece before it
 */
public record MailStep(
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
        long step,
        Long delayDays) {}
