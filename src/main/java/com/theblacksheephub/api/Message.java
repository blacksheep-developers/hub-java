// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param channel One of: text, email.
 * @param direction One of: sent, received.
 * @param sentBy Who sent it, when it was sent. One of: agent, app, automatic.
 */
public record Message(
        long id,
        long contactId,
        String channel,
        String direction,
        String subject,
        String text,
        String sentBy,
        OffsetDateTime createdAt) {}
