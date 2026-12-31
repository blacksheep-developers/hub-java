// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 *
 * @param isAgent The agent this app works for
 */
public record TaskPerson(
        long id,
        String name,
        boolean isAgent) {}
