// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The groups part of the API. */
public final class GroupsApi {
    private final Transport http;

    GroupsApi(Transport http) {
        this.http = http;
    }

    /** List groups. Needs `contacts:read`. */
    public GroupList list() {
        return http.send("GET", "/groups", null, null, null, GroupList.class);
    }

    /** Add a group. Needs `contacts:write`. */
    public Group create(GroupCreate body) {
        return create(body, Transport.newKey());
    }

    /** Add a group. Needs `contacts:write`. */
    public Group create(GroupCreate body, String idempotencyKey) {
        return http.send("POST", "/groups", null, body, idempotencyKey, Group.class);
    }

    /** Get a group. Needs `contacts:read`. */
    public Group get(long groupId) {
        return http.send("GET", "/groups/" + groupId, null, null, null, Group.class);
    }

    /** Remove a group. Its contacts stay. Needs `contacts:write`. */
    public void delete(long groupId) {
        http.send("DELETE", "/groups/" + groupId, null, null, null, null);
    }

    /** Put contacts in a group. Needs `contacts:write`. */
    public Group addContacts(long groupId, GroupAdd body) {
        return addContacts(groupId, body, Transport.newKey());
    }

    /** Put contacts in a group. Needs `contacts:write`. */
    public Group addContacts(long groupId, GroupAdd body, String idempotencyKey) {
        return http.send("POST", "/groups/" + groupId + "/contacts", null, body, idempotencyKey, Group.class);
    }

    /** Take a contact out of a group. Needs `contacts:write`. */
    public void removeContact(long groupId, long contactId) {
        http.send("DELETE", "/groups/" + groupId + "/contacts/" + contactId, null, null, null, null);
    }
}
