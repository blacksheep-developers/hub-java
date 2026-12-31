// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/** Values to send. */
public final class TaskCreate extends Body {
    public TaskCreate description(String description) {
        put("description", description);
        return this;
    }

    public TaskCreate dueDate(LocalDate dueDate) {
        put("due_date", dueDate == null ? null : dueDate.toString());
        return this;
    }

    /** 24 hour, Central: 14:30 */
    public TaskCreate dueTime(String dueTime) {
        put("due_time", dueTime);
        return this;
    }

    /** One of: low, medium, high, urgent. */
    public TaskCreate priority(String priority) {
        put("priority", priority);
        return this;
    }

    /** Someone on the agent's team, from `listTaskPeople` */
    public TaskCreate assignedTo(Long assignedTo) {
        put("assigned_to", assignedTo);
        return this;
    }

    public TaskCreate title(String title) {
        put("title", title);
        return this;
    }

    public TaskCreate contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }
}
