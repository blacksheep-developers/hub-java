// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The classes part of the API. */
public final class ClassesApi {
    private final Transport http;

    ClassesApi(Transport http) {
        this.http = http;
    }

    /** List upcoming CE classes. Needs `classes:read`. */
    public CeClassList list() {
        return http.send("GET", "/classes", null, null, null, CeClassList.class);
    }
}
