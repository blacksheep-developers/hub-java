// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The tasks part of the API. */
public final class TasksApi {
    private final Transport http;

    TasksApi(Transport http) {
        this.http = http;
    }

    /** List tasks. Needs `tasks:read`. */
    public TaskPage list() {
        return list(null);
    }

    /** List tasks. Needs `tasks:read`. */
    public TaskPage list(TasksListQuery query) {
        return http.send("GET", "/tasks", query, null, null, TaskPage.class);
    }

    /** List tasks, page after page. Needs `tasks:read`. */
    public Iterable<Task> all() {
        return all(null);
    }

    /** List tasks, page after page. Needs `tasks:read`. */
    public Iterable<Task> all(TasksListQuery query) {
        return http.pages("/tasks", query, TaskPage.class);
    }

    /** Add a task. Needs `tasks:write`. */
    public Task create(TaskCreate body) {
        return create(body, Transport.newKey());
    }

    /** Add a task. Needs `tasks:write`. */
    public Task create(TaskCreate body, String idempotencyKey) {
        return http.send("POST", "/tasks", null, body, idempotencyKey, Task.class);
    }

    /** List who a task can be given to. Needs `tasks:read`. */
    public TaskPeople people() {
        return http.send("GET", "/tasks/people", null, null, null, TaskPeople.class);
    }

    /** Get a task. Needs `tasks:read`. */
    public Task get(long taskId) {
        return http.send("GET", "/tasks/" + taskId, null, null, null, Task.class);
    }

    /** Change, finish or reopen a task. Needs `tasks:write`. */
    public Task update(long taskId, TaskUpdate body) {
        return http.send("PATCH", "/tasks/" + taskId, null, body, null, Task.class);
    }

    /** Remove a task. Needs `tasks:write`. */
    public void delete(long taskId) {
        http.send("DELETE", "/tasks/" + taskId, null, null, null, null);
    }
}
