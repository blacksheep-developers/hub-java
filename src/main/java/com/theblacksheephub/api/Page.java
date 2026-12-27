package com.theblacksheephub.api;

import java.util.List;

/** One page of a list. */
public interface Page<T> {
    List<T> data();

    String nextCursor();
}
