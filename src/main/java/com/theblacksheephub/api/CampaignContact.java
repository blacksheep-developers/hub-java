// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/**
 * A record the API returns.
 */
public record CampaignContact(
        long id,
        long campaignId,
        long contactId,
        String status,
        Long nextStep,
        OffsetDateTime nextStepAt,
        OffsetDateTime startedAt) {}
