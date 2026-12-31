// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * A record the API returns.
 *
 * @param doNotContact Do not call, text or email this person
 * @param textOptOut Do not text this person
 * @param emailOptOut Send this person no marketing email
 * @param withheld Fields the Hub has a value for but cannot share, such as a skip traced phone
 */
public record Contact(
        long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String phoneSecondary,
        String company,
        String jobTitle,
        String address,
        String city,
        String state,
        String zip,
        String country,
        String source,
        String marketingChannel,
        String marketingCampaign,
        String type,
        String notes,
        List<String> tags,
        String stage,
        boolean doNotContact,
        boolean textOptOut,
        boolean emailOptOut,
        List<String> withheld,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {}
