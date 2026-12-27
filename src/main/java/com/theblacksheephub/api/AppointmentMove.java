// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Values to send. */
public final class AppointmentMove extends Body {
    public AppointmentMove startsAt(OffsetDateTime startsAt) {
        put("starts_at", startsAt);
        return this;
    }
}
