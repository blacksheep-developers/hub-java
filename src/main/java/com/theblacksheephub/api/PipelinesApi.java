// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The pipelines part of the API. */
public final class PipelinesApi {
    private final Transport http;

    PipelinesApi(Transport http) {
        this.http = http;
    }

    /** List pipelines and their stages. Needs `deals:read`. */
    public PipelineList list() {
        return http.send("GET", "/pipelines", null, null, null, PipelineList.class);
    }
}
