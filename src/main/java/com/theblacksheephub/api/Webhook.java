// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * A record the API returns.
 *
 * @param status One of: active, disabled.
 */
public record Webhook(
        long id,
        String url,
        List<String> events,
        String status,
        OffsetDateTime failingSince,
        OffsetDateTime createdAt) {}
