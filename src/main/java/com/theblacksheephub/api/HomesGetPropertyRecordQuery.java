// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Narrows a list. Leave out what you do not need. */
public final class HomesGetPropertyRecordQuery extends Body {
    /** The street address, with any unit: 100 Sample St */
    public HomesGetPropertyRecordQuery address(String address) {
        put("address", address);
        return this;
    }

    /** Its five digit ZIP code */
    public HomesGetPropertyRecordQuery zip(String zip) {
        put("zip", zip);
        return this;
    }
}
