// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The lists part of the API. */
public final class ListsApi {
    private final Transport http;

    ListsApi(Transport http) {
        this.http = http;
    }

    /** List lead lists. Needs `lists:read`. */
    public LeadListPage list() {
        return http.send("GET", "/lists", null, null, null, LeadListPage.class);
    }

    /** List who is on a lead list. Needs `lists:read`. */
    public ContactPage listContacts(long listId) {
        return listContacts(listId, null);
    }

    /** List who is on a lead list. Needs `lists:read`. */
    public ContactPage listContacts(long listId, ListsListContactsQuery query) {
        return http.send("GET", "/lists/" + listId + "/contacts", query, null, null, ContactPage.class);
    }

    /** List who is on a lead list, page after page. Needs `lists:read`. */
    public Iterable<Contact> listContactsAll(long listId) {
        return listContactsAll(listId, null);
    }

    /** List who is on a lead list, page after page. Needs `lists:read`. */
    public Iterable<Contact> listContactsAll(long listId, ListsListContactsQuery query) {
        return http.pages("/lists/" + listId + "/contacts", query, ContactPage.class);
    }

    /** Buy more leads for a list, from the agent's wallet. Needs `leads:buy`. */
    public Purchase buy(long listId, BuyLeads body) {
        return buy(listId, body, Transport.newKey());
    }

    /** Buy more leads for a list, from the agent's wallet. Needs `leads:buy`. */
    public Purchase buy(long listId, BuyLeads body, String idempotencyKey) {
        return http.send("POST", "/lists/" + listId + "/buy", null, body, idempotencyKey, Purchase.class);
    }
}
