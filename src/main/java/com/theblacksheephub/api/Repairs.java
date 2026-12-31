// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param fullCents To make it like new
 * @param rentReadyCents To make it ready to rent
 * @param basis One of: estimate, sent.
 */
public record Repairs(
        Long fullCents,
        Long rentReadyCents,
        String basis) {}
