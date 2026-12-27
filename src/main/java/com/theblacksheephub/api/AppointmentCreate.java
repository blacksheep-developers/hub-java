// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Values to send. */
public final class AppointmentCreate extends Body {
    public AppointmentCreate contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    /** With an offset: 2027-02-03T09:00:00-06:00 */
    public AppointmentCreate startsAt(OffsetDateTime startsAt) {
        put("starts_at", startsAt);
        return this;
    }

    public AppointmentCreate place(String place) {
        put("place", place);
        return this;
    }

    /** For the agent. The contact never sees it. */
    public AppointmentCreate note(String note) {
        put("note", note);
        return this;
    }

    /** Text or email the contact as the agent, now and before the visit */
    public AppointmentCreate tellContact(Boolean tellContact) {
        put("tell_contact", tellContact);
        return this;
    }
}
