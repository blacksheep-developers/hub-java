// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Narrows a list. Leave out what you do not need. */
public final class ContactsListQuery extends Body {
    public ContactsListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public ContactsListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    public ContactsListQuery email(String email) {
        put("email", email);
        return this;
    }

    public ContactsListQuery phone(String phone) {
        put("phone", phone);
        return this;
    }

    /** Name, company or address */
    public ContactsListQuery q(String q) {
        put("q", q);
        return this;
    }

    public ContactsListQuery updatedSince(OffsetDateTime updatedSince) {
        put("updated_since", updatedSince);
        return this;
    }

    public ContactsListQuery groupId(Long groupId) {
        put("group_id", groupId);
        return this;
    }
}
