// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param status One of: pending, delivered, failed.
 * @param lastResponse The HTTP status you answered
 */
public record Delivery(
        long id,
        String eventId,
        String event,
        String status,
        long attempts,
        Long lastResponse,
        OffsetDateTime nextAttemptAt,
        OffsetDateTime createdAt) {}
