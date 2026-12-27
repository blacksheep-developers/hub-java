// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** The account part of the API. */
public final class AccountApi {
    private final Transport http;

    AccountApi(Transport http) {
        this.http = http;
    }

    /** Check a key: its app, its permissions and its spending. */
    public Me me() {
        return http.send("GET", "/me", null, null, null, Me.class);
    }

    /** Get the agent's profile. Needs `profile:read`. */
    public Profile profile() {
        return http.send("GET", "/profile", null, null, null, Profile.class);
    }
}
