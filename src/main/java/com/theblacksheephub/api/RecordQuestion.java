// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** In the body, so an address never sits in a web log. */
public final class RecordQuestion extends Body {
    /** The street address, with any unit: 100 Sample St */
    public RecordQuestion address(String address) {
        put("address", address);
        return this;
    }

    /** Its five digit ZIP code */
    public RecordQuestion zip(String zip) {
        put("zip", zip);
        return this;
    }
}
