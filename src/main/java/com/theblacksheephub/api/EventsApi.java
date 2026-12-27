// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The events part of the API. */
public final class EventsApi {
    private final Transport http;

    EventsApi(Transport http) {
        this.http = http;
    }

    /** List upcoming Hub events. Needs `events:read`. */
    public EventList list() {
        return http.send("GET", "/events", null, null, null, EventList.class);
    }
}
