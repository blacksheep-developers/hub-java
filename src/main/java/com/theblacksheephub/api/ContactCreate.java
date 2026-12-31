// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/** Values to send. */
public final class ContactCreate extends Body {
    public ContactCreate lastName(String lastName) {
        put("last_name", lastName);
        return this;
    }

    public ContactCreate email(String email) {
        put("email", email);
        return this;
    }

    public ContactCreate phone(String phone) {
        put("phone", phone);
        return this;
    }

    public ContactCreate phoneSecondary(String phoneSecondary) {
        put("phone_secondary", phoneSecondary);
        return this;
    }

    public ContactCreate company(String company) {
        put("company", company);
        return this;
    }

    public ContactCreate jobTitle(String jobTitle) {
        put("job_title", jobTitle);
        return this;
    }

    public ContactCreate address(String address) {
        put("address", address);
        return this;
    }

    public ContactCreate city(String city) {
        put("city", city);
        return this;
    }

    public ContactCreate state(String state) {
        put("state", state);
        return this;
    }

    public ContactCreate zip(String zip) {
        put("zip", zip);
        return this;
    }

    public ContactCreate country(String country) {
        put("country", country);
        return this;
    }

    /** Where this person came from */
    public ContactCreate source(String source) {
        put("source", source);
        return this;
    }

    /** How your marketing reached them, like Direct mail */
    public ContactCreate marketingChannel(String marketingChannel) {
        put("marketing_channel", marketingChannel);
        return this;
    }

    /** Which campaign, like October postcards */
    public ContactCreate marketingCampaign(String marketingCampaign) {
        put("marketing_campaign", marketingCampaign);
        return this;
    }

    public ContactCreate notes(String notes) {
        put("notes", notes);
        return this;
    }

    /** Buyer, Seller, Lead and so on */
    public ContactCreate type(String type) {
        put("type", type);
        return this;
    }

    /** Where they are with the agent. One of: prospect, new, contacted, appointment, agreement, closed, nurture, dead. */
    public ContactCreate stage(String stage) {
        put("stage", stage);
        return this;
    }

    /** Replaces every tag */
    public ContactCreate tags(List<String> tags) {
        put("tags", tags);
        return this;
    }

    /** true: nobody calls, texts or emails them. Only the agent can undo it. */
    public ContactCreate doNotContact(Boolean doNotContact) {
        put("do_not_contact", doNotContact);
        return this;
    }

    /** true: no more texts. Only the agent or the person can undo it. */
    public ContactCreate textOptOut(Boolean textOptOut) {
        put("text_opt_out", textOptOut);
        return this;
    }

    /** true: no more marketing email. Only the agent or the person can undo it. */
    public ContactCreate emailOptOut(Boolean emailOptOut) {
        put("email_opt_out", emailOptOut);
        return this;
    }

    public ContactCreate firstName(String firstName) {
        put("first_name", firstName);
        return this;
    }
}
