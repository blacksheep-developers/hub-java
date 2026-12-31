// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The contacts part of the API. */
public final class ContactsApi {
    private final Transport http;

    ContactsApi(Transport http) {
        this.http = http;
    }

    /** List contacts. Needs `contacts:read`. */
    public ContactPage list() {
        return list(null);
    }

    /** List contacts. Needs `contacts:read`. */
    public ContactPage list(ContactsListQuery query) {
        return http.send("GET", "/contacts", query, null, null, ContactPage.class);
    }

    /** List contacts, page after page. Needs `contacts:read`. */
    public Iterable<Contact> all() {
        return all(null);
    }

    /** List contacts, page after page. Needs `contacts:read`. */
    public Iterable<Contact> all(ContactsListQuery query) {
        return http.pages("/contacts", query, ContactPage.class);
    }

    /** Add a contact. Needs `contacts:write`. */
    public Contact create(ContactCreate body) {
        return create(body, Transport.newKey());
    }

    /** Add a contact. Needs `contacts:write`. */
    public Contact create(ContactCreate body, String idempotencyKey) {
        return http.send("POST", "/contacts", null, body, idempotencyKey, Contact.class);
    }

    /** Get a contact. Needs `contacts:read`. */
    public Contact get(long contactId) {
        return http.send("GET", "/contacts/" + contactId, null, null, null, Contact.class);
    }

    /** Change a contact. Needs `contacts:write`. */
    public Contact update(long contactId, ContactUpdate body) {
        return http.send("PATCH", "/contacts/" + contactId, null, body, null, Contact.class);
    }

    /** Remove a contact. Needs `contacts:write`. */
    public void delete(long contactId) {
        http.send("DELETE", "/contacts/" + contactId, null, null, null, null);
    }

    /** Merge a duplicate into a contact. Needs `contacts:write`. */
    public Contact merge(long contactId, ContactMerge body) {
        return http.send("POST", "/contacts/" + contactId + "/merge", null, body, null, Contact.class);
    }
}
