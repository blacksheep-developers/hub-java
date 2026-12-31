// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The messages part of the API. */
public final class MessagesApi {
    private final Transport http;

    MessagesApi(Transport http) {
        this.http = http;
    }

    /** List texts and emails with a contact. Needs `messages:read`. */
    public MessagePage list(long contactId) {
        return list(contactId, null);
    }

    /** List texts and emails with a contact. Needs `messages:read`. */
    public MessagePage list(long contactId, MessagesListQuery query) {
        return http.send("GET", "/contacts/" + contactId + "/messages", query, null, null, MessagePage.class);
    }

    /** List texts and emails with a contact, page after page. Needs `messages:read`. */
    public Iterable<Message> all(long contactId) {
        return all(contactId, null);
    }

    /** List texts and emails with a contact, page after page. Needs `messages:read`. */
    public Iterable<Message> all(long contactId, MessagesListQuery query) {
        return http.pages("/contacts/" + contactId + "/messages", query, MessagePage.class);
    }

    /** Send one text or email. Needs `messages:send`. */
    public Message send(long contactId, MessageCreate body) {
        return send(contactId, body, Transport.newKey());
    }

    /** Send one text or email. Needs `messages:send`. */
    public Message send(long contactId, MessageCreate body, String idempotencyKey) {
        return http.send("POST", "/contacts/" + contactId + "/messages", null, body, idempotencyKey, Message.class);
    }
}
