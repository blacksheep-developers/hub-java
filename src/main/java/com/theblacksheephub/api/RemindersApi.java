// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The reminders part of the API. */
public final class RemindersApi {
    private final Transport http;

    RemindersApi(Transport http) {
        this.http = http;
    }

    /** List reminders. Needs `reminders:read`. */
    public ReminderPage list() {
        return list(null);
    }

    /** List reminders. Needs `reminders:read`. */
    public ReminderPage list(RemindersListQuery query) {
        return http.send("GET", "/reminders", query, null, null, ReminderPage.class);
    }

    /** List reminders, page after page. Needs `reminders:read`. */
    public Iterable<Reminder> all() {
        return all(null);
    }

    /** List reminders, page after page. Needs `reminders:read`. */
    public Iterable<Reminder> all(RemindersListQuery query) {
        return http.pages("/reminders", query, ReminderPage.class);
    }

    /** Add a reminder. Needs `reminders:write`. */
    public Reminder create(ReminderCreate body) {
        return create(body, Transport.newKey());
    }

    /** Add a reminder. Needs `reminders:write`. */
    public Reminder create(ReminderCreate body, String idempotencyKey) {
        return http.send("POST", "/reminders", null, body, idempotencyKey, Reminder.class);
    }

    /** Get a reminder. Needs `reminders:read`. */
    public Reminder get(long reminderId) {
        return http.send("GET", "/reminders/" + reminderId, null, null, null, Reminder.class);
    }

    /** Change, finish or reopen a reminder. Needs `reminders:write`. */
    public Reminder update(long reminderId, ReminderUpdate body) {
        return http.send("PATCH", "/reminders/" + reminderId, null, body, null, Reminder.class);
    }

    /** Remove a reminder. Needs `reminders:write`. */
    public void delete(long reminderId) {
        http.send("DELETE", "/reminders/" + reminderId, null, null, null, null);
    }
}
