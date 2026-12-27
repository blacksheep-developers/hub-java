// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Narrows a list. Leave out what you do not need. */
public final class AppointmentsListQuery extends Body {
    public AppointmentsListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public AppointmentsListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    public AppointmentsListQuery contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    /** One of: set, canceled. */
    public AppointmentsListQuery status(String status) {
        put("status", status);
        return this;
    }

    public AppointmentsListQuery startsAfter(OffsetDateTime startsAfter) {
        put("starts_after", startsAfter);
        return this;
    }
}
