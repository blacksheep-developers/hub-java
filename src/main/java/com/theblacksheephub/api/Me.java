// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param mode One of: live, test.
 * @param agentId null for a test key
 */
public record Me(
        String app,
        String mode,
        Long agentId,
        List<String> permissions,
        long monthlyCapCents,
        long spentThisMonthCents) {}
