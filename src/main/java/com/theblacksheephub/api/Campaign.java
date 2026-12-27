// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param status Only an active campaign sends anything
 */
public record Campaign(
        long id,
        String name,
        String description,
        String status,
        long activeContacts,
        OffsetDateTime createdAt) {}
