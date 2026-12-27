// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param priceCents The public price. StepStone agents attend free.
 */
public record CeClass(
        long id,
        String name,
        String description,
        String trecNumber,
        double ceHours,
        String instructor,
        OffsetDateTime startsAt,
        OffsetDateTime endsAt,
        String timezone,
        String format,
        long priceCents,
        Long spotsLeft,
        String place,
        String address,
        String city,
        String state,
        String zip,
        String url) {}
