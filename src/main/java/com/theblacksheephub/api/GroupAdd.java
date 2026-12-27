// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** Values to send. */
public final class GroupAdd extends Body {
    public GroupAdd contactIds(List<Long> contactIds) {
        put("contact_ids", contactIds);
        return this;
    }
}
