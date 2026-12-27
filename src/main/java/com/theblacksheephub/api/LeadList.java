// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param priceCents What one more lead costs, or null
 */
public record LeadList(
        long id,
        String name,
        String kind,
        String status,
        long contactCount,
        Long priceCents,
        boolean canBuy) {}
