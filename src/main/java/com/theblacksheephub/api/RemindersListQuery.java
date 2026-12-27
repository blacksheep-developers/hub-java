// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class RemindersListQuery extends Body {
    public RemindersListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public RemindersListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    public RemindersListQuery completed(Boolean completed) {
        put("completed", completed);
        return this;
    }
}
