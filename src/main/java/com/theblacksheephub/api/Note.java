// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 */
public record Note(
        long id,
        long contactId,
        String text,
        boolean pinned,
        String author,
        OffsetDateTime createdAt) {}
