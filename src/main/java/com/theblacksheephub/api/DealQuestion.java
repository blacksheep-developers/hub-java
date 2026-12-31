// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

/** Only the address is needed. Anything you send is used instead of our own figure. */
public final class DealQuestion extends Body {
    /** Street, city and ZIP code: 100 Sample St, Austin, TX 78701 */
    public DealQuestion address(String address) {
        put("address", address);
        return this;
    }

    /** What you would pay for it */
    public DealQuestion priceCents(Long priceCents) {
        put("price_cents", priceCents);
        return this;
    }

    /** Repairs to make it like new, before any cushion. The agent's cushion, 10% unless they changed it, is added. */
    public DealQuestion repairsCents(Long repairsCents) {
        put("repairs_cents", repairsCents);
        return this;
    }

    /** Worth fixed up */
    public DealQuestion arvCents(Long arvCents) {
        put("arv_cents", arvCents);
        return this;
    }

    /** Worth today */
    public DealQuestion asIsCents(Long asIsCents) {
        put("as_is_cents", asIsCents);
        return this;
    }

    /** Rent a month */
    public DealQuestion rentCents(Long rentCents) {
        put("rent_cents", rentCents);
        return this;
    }

    /** A is like new, C needs cosmetic work, F is a gut job. One of: A, B, C, D, F. */
    public DealQuestion condition(String condition) {
        put("condition", condition);
        return this;
    }

    public DealQuestion beds(Long beds) {
        put("beds", beds);
        return this;
    }

    public DealQuestion baths(Double baths) {
        put("baths", baths);
        return this;
    }

    public DealQuestion sqft(Long sqft) {
        put("sqft", sqft);
        return this;
    }

    public DealQuestion yearBuilt(Long yearBuilt) {
        put("year_built", yearBuilt);
        return this;
    }
}
