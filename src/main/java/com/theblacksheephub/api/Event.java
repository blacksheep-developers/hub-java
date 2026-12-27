// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 */
public record Event(
        long id,
        String title,
        String kind,
        String descriptionHtml,
        String format,
        OffsetDateTime startsAt,
        OffsetDateTime endsAt,
        String timezone,
        String market,
        String place,
        String address,
        String city,
        String state,
        String zip,
        long priceCents,
        boolean hasCeCredit,
        String url) {}
