// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Send only what changes. */
public final class ReminderUpdate extends Body {
    public ReminderUpdate title(String title) {
        put("title", title);
        return this;
    }

    public ReminderUpdate remindAt(OffsetDateTime remindAt) {
        put("remind_at", remindAt);
        return this;
    }

    public ReminderUpdate description(String description) {
        put("description", description);
        return this;
    }

    public ReminderUpdate completed(Boolean completed) {
        put("completed", completed);
        return this;
    }
}
