// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/** Narrows a list. Leave out what you do not need. */
public final class TasksListQuery extends Body {
    public TasksListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public TasksListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    /** One of: pending, in_progress, completed. */
    public TasksListQuery status(String status) {
        put("status", status);
        return this;
    }

    public TasksListQuery contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    public TasksListQuery dueBefore(LocalDate dueBefore) {
        put("due_before", dueBefore == null ? null : dueBefore.toString());
        return this;
    }
}
