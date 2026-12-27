// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class DealsListQuery extends Body {
    public DealsListQuery limit(Long limit) {
        put("limit", limit);
        return this;
    }

    public DealsListQuery cursor(String cursor) {
        put("cursor", cursor);
        return this;
    }

    public DealsListQuery pipelineId(Long pipelineId) {
        put("pipeline_id", pipelineId);
        return this;
    }

    public DealsListQuery contactId(Long contactId) {
        put("contact_id", contactId);
        return this;
    }

    public DealsListQuery archived(Boolean archived) {
        put("archived", archived);
        return this;
    }
}
