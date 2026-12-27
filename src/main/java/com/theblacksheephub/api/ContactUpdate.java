// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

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

    public ContactUpdate notes(String notes) {
        put("notes", notes);
        return this;
    }

    /** Buyer, Seller, Lead and so on */
    public ContactUpdate type(String type) {
        put("type", type);
        return this;
    }

    public ContactUpdate firstName(String firstName) {
        put("first_name", firstName);
        return this;
    }
}
