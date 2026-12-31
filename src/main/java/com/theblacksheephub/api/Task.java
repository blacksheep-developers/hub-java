// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;
import java.time.OffsetDateTime;

/**
 * A record the API returns.
 *
 * @param status One of: pending, in_progress, completed.
 * @param priority One of: low, medium, high, urgent.
 * @param assignedTo Who it is for
 */
public record Task(
        long id,
        String title,
        String description,
        String status,
        String priority,
        LocalDate dueDate,
        String dueTime,
        Long contactId,
        Long assignedTo,
        OffsetDateTime completedAt,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt) {}
