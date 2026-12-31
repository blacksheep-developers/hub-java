// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Values to send. */
public final class ContactMerge extends Body {
    /** The contact that goes away. Everything on it moves. */
    public ContactMerge duplicateId(Long duplicateId) {
        put("duplicate_id", duplicateId);
        return this;
    }
}
