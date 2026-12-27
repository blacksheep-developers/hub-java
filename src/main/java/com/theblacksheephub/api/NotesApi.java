// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The notes part of the API. */
public final class NotesApi {
    private final Transport http;

    NotesApi(Transport http) {
        this.http = http;
    }

    /** List a contact's notes. Needs `notes:read`. */
    public NoteList list(long contactId) {
        return http.send("GET", "/contacts/" + contactId + "/notes", null, null, null, NoteList.class);
    }

    /** Add a note to a contact. Needs `notes:write`. */
    public Note create(long contactId, NoteCreate body) {
        return create(contactId, body, Transport.newKey());
    }

    /** Add a note to a contact. Needs `notes:write`. */
    public Note create(long contactId, NoteCreate body, String idempotencyKey) {
        return http.send("POST", "/contacts/" + contactId + "/notes", null, body, idempotencyKey, Note.class);
    }
}
