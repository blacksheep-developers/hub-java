// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param isOwnDeals True for the agent's own deals, such as wholesale, not a client's
 */
public record Pipeline(
        long id,
        String name,
        boolean isDefault,
        boolean isShared,
        boolean isOwnDeals,
        List<Stage> stages) {}
