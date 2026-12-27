// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 *
 * @param nextCursor Send as `cursor` for the next page
 */
public record ContactPage(
        List<Contact> data,
        String nextCursor) implements Page<Contact> {}
