// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param status One of: set, canceled.
 * @param bookedBy One of: agent, contact.
 */
public record Appointment(
        long id,
        long contactId,
        OffsetDateTime startsAt,
        long minutes,
        String place,
        String note,
        String status,
        String bookedBy,
        boolean tellContact,
        OffsetDateTime createdAt) {}
