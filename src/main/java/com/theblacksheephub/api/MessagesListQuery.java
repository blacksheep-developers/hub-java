// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class MessagesListQuery extends Body {
    public MessagesListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public MessagesListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }
}
