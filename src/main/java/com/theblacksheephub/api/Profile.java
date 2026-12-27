// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/**
 * A record the API returns.
 */
public record Profile(
        long id,
        String firstName,
        String lastName,
        String name,
        String title,
        String email,
        String phone,
        String licenseNumber,
        String bio,
        String photoUrl) {}
