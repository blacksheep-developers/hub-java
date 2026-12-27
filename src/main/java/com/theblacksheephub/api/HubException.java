package com.theblacksheephub.api;

/** The API said no, or could not be reached (then status is 0 and code is "connection"). */
public final class HubException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final int status;
    private final String code;
    private final String field;
    private final String requestId;

    HubException(String message, int status, String code, String field, String requestId, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.code = code;
        this.field = field;
        this.requestId = requestId;
    }

    /** The HTTP status, or 0 when the Hub could not be reached. */
    public int status() {
        return status;
    }

    public String code() {
        return code;
    }

    /** The value that was refused, or null. */
    public String field() {
        return field;
    }

    /** Send this to us with a question. */
    public String requestId() {
        return requestId;
    }
}
