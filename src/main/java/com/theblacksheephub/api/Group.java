// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 */
public record Group(
        long id,
        String name,
        String description,
        long contactCount) {}
