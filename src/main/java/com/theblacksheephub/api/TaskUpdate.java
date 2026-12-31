// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/** Send only what changes. */
public final class TaskUpdate extends Body {
    public TaskUpdate description(String description) {
        put("description", description);
        return this;
    }

    public TaskUpdate dueDate(LocalDate dueDate) {
        put("due_date", dueDate == null ? null : dueDate.toString());
        return this;
    }

    /** 24 hour, Central: 14:30 */
    public TaskUpdate dueTime(String dueTime) {
        put("due_time", dueTime);
        return this;
    }

    /** One of: low, medium, high, urgent. */
    public TaskUpdate priority(String priority) {
        put("priority", priority);
        return this;
    }

    /** Someone on the agent's team, from `listTaskPeople` */
    public TaskUpdate assignedTo(Long assignedTo) {
        put("assigned_to", assignedTo);
        return this;
    }

    public TaskUpdate title(String title) {
        put("title", title);
        return this;
    }

    /** true finishes it, false reopens it */
    public TaskUpdate completed(Boolean completed) {
        put("completed", completed);
        return this;
    }
}
