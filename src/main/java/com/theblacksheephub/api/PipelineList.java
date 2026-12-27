// Made by sdks/generate.py from the API description. Change that, not this.
package com.theblacksheephub.api;

import java.util.List;

/**
 * A record the API returns.
 */
public record PipelineList(
        List<Pipeline> data,
        String nextCursor) implements Page<Pipeline> {}
