// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Values to send. */
public final class NoteCreate extends Body {
    public NoteCreate text(String text) {
        put("text", text);
        return this;
    }

    /** Keep it above the other notes */
    public NoteCreate pinned(Boolean pinned) {
        put("pinned", pinned);
        return this;
    }
}
