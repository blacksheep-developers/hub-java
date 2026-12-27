// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class ListsListContactsQuery extends Body {
    public ListsListContactsQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public ListsListContactsQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }
}
