// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.OffsetDateTime;

/** Values to send. */
public final class ReminderCreate extends Body {
    public ReminderCreate title(String title) {
        put("title", title);
        return this;
    }

    /** With an offset: 2027-02-03T09:00:00-06:00 */
    public ReminderCreate remindAt(OffsetDateTime remindAt) {
        put("remind_at", remindAt);
        return this;
    }

    public ReminderCreate description(String description) {
        put("description", description);
        return this;
    }

    public ReminderCreate contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    /** One of: one_time, daily, weekly, monthly, yearly. */
    public ReminderCreate repeats(String repeats) {
        put("repeats", repeats);
        return this;
    }

    /** Email the agent too, not only the Hub's bell */
    public ReminderCreate email(Boolean email) {
        put("email", email);
        return this;
    }
}
