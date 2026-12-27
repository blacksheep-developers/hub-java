package com.theblacksheephub.api;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/** Values to send: only the ones you set. Setting one to null empties it. */
public abstract class Body {
    final Map<String, Object> values = new LinkedHashMap<>();

    void put(String name, Object value) {
        values.put(name, value instanceof OffsetDateTime at ? at.toString() : value);
    }
}
