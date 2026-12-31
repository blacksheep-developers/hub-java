// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** Send only what changes. */
public final class ContactUpdate extends Body {
    public ContactUpdate lastName(String lastName) {
        put("last_name", lastName);
        return this;
    }

    public ContactUpdate email(String email) {
        put("email", email);
        return this;
    }

    public ContactUpdate phone(String phone) {
        put("phone", phone);
        return this;
    }

    public ContactUpdate phoneSecondary(String phoneSecondary) {
        put("phone_secondary", phoneSecondary);
        return this;
    }

    public ContactUpdate company(String company) {
        put("company", company);
        return this;
    }

    public ContactUpdate jobTitle(String jobTitle) {
        put("job_title", jobTitle);
        return this;
    }

    public ContactUpdate address(String address) {
        put("address", address);
        return this;
    }

    public ContactUpdate city(String city) {
        put("city", city);
        return this;
    }

    public ContactUpdate state(String state) {
        put("state", state);
        return this;
    }

    public ContactUpdate zip(String zip) {
        put("zip", zip);
        return this;
    }

    public ContactUpdate country(String country) {
        put("country", country);
        return this;
    }

    /** Where this person came from */
    public ContactUpdate source(String source) {
        put("source", source);
        return this;
    }

    /** How your marketing reached them, like Direct mail */
    public ContactUpdate marketingChannel(String marketingChannel) {
        put("marketing_channel", marketingChannel);
        return this;
    }

    /** Which campaign, like October postcards */
    public ContactUpdate marketingCampaign(String marketingCampaign) {
        put("marketing_campaign", marketingCampaign);
        return this;
    }

    public ContactUpdate notes(String notes) {
        put("notes", notes);
        return this;
    }

    /** Buyer, Seller, Lead and so on */
    public ContactUpdate type(String type) {
        put("type", type);
        return this;
    }

    /** Where they are with the agent. One of: prospect, new, contacted, appointment, agreement, closed, nurture, dead. */
    public ContactUpdate stage(String stage) {
        put("stage", stage);
        return this;
    }

    /** Replaces every tag */
    public ContactUpdate tags(List<String> tags) {
        put("tags", tags);
        return this;
    }

    /** true: nobody calls, texts or emails them. Only the agent can undo it. */
    public ContactUpdate doNotContact(Boolean doNotContact) {
        put("do_not_contact", doNotContact);
        return this;
    }

    /** true: no more texts. Only the agent or the person can undo it. */
    public ContactUpdate textOptOut(Boolean textOptOut) {
        put("text_opt_out", textOptOut);
        return this;
    }

    /** true: no more marketing email. Only the agent or the person can undo it. */
    public ContactUpdate emailOptOut(Boolean emailOptOut) {
        put("email_opt_out", emailOptOut);
        return this;
    }

    public ContactUpdate firstName(String firstName) {
        put("first_name", firstName);
        return this;
    }

    /** Adds to their tags */
    public ContactUpdate addTags(List<String> addTags) {
        put("add_tags", addTags);
        return this;
    }

    /** Takes tags off */
    public ContactUpdate removeTags(List<String> removeTags) {
        put("remove_tags", removeTags);
        return this;
    }
}
