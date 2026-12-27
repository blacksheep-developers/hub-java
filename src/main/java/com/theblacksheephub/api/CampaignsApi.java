// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** The campaigns part of the API. */
public final class CampaignsApi {
    private final Transport http;

    CampaignsApi(Transport http) {
        this.http = http;
    }

    /** List campaigns. Needs `campaigns:read`. */
    public CampaignList list() {
        return http.send("GET", "/campaigns", null, null, null, CampaignList.class);
    }

    /** List who is in a campaign. Needs `campaigns:read`. */
    public CampaignContactPage listContacts(long campaignId) {
        return listContacts(campaignId, null);
    }

    /** List who is in a campaign. Needs `campaigns:read`. */
    public CampaignContactPage listContacts(long campaignId, CampaignsListContactsQuery query) {
        return http.send("GET", "/campaigns/" + campaignId + "/contacts", query, null, null, CampaignContactPage.class);
    }

    /** List who is in a campaign, page after page. Needs `campaigns:read`. */
    public Iterable<CampaignContact> listContactsAll(long campaignId) {
        return listContactsAll(campaignId, null);
    }

    /** List who is in a campaign, page after page. Needs `campaigns:read`. */
    public Iterable<CampaignContact> listContactsAll(long campaignId, CampaignsListContactsQuery query) {
        return http.pages("/campaigns/" + campaignId + "/contacts", query, CampaignContactPage.class);
    }

    /** Put a contact in a campaign. Needs `campaigns:write`. */
    public CampaignContact addContact(long campaignId, CampaignAdd body) {
        return addContact(campaignId, body, Transport.newKey());
    }

    /** Put a contact in a campaign. Needs `campaigns:write`. */
    public CampaignContact addContact(long campaignId, CampaignAdd body, String idempotencyKey) {
        return http.send("POST", "/campaigns/" + campaignId + "/contacts", null, body, idempotencyKey, CampaignContact.class);
    }

    /** Stop a campaign for a contact. Needs `campaigns:write`. */
    public void stopContact(long campaignId, long contactId) {
        http.send("DELETE", "/campaigns/" + campaignId + "/contacts/" + contactId, null, null, null, null);
    }
}
