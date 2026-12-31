// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Goes out from the agent's own number or email address, as the agent. */
public final class MessageCreate extends Body {
    /** One of: text, email. */
    public MessageCreate channel(String channel) {
        put("channel", channel);
        return this;
    }

    /** What to say. A text can be 1,200 characters at most. */
    public MessageCreate text(String text) {
        put("text", text);
        return this;
    }

    /** For an email */
    public MessageCreate subject(String subject) {
        put("subject", subject);
        return this;
    }
}
