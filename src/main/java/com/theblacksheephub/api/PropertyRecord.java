// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.time.LocalDate;

/**
 * A record the API returns.
 *
 * @param confidential The county hides this owner
 * @param marketValueCents The county's value
 * @param asOf When the county's file is from
 */
public record PropertyRecord(
        String county,
        String address,
        String city,
        String zip,
        String ownerName,
        boolean confidential,
        String mailingAddress,
        String mailingCity,
        String mailingState,
        String mailingZip,
        Long yearBuilt,
        Long livingSqft,
        Double landAcres,
        Long marketValueCents,
        Long taxYear,
        LocalDate asOf) {}
