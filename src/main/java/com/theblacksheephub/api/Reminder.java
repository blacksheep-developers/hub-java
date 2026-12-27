// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param repeats One of: one_time, daily, weekly, monthly, yearly.
 */
public record Reminder(
        long id,
        String title,
        String description,
        OffsetDateTime remindAt,
        String repeats,
        boolean completed,
        Long contactId,
        OffsetDateTime createdAt) {}
