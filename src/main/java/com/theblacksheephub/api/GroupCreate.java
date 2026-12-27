// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Values to send. */
public final class GroupCreate extends Body {
    public GroupCreate name(String name) {
        put("name", name);
        return this;
    }

    public GroupCreate description(String description) {
        put("description", description);
        return this;
    }
}
