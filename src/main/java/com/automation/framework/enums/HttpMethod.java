package com.automation.framework.enums;

import java.util.Locale;

/**
 * Enum representing supported HTTP methods.
 * Provides utility methods for safer and cleaner usage.
 */
public enum HttpMethod {

    GET,
    POST,
    PUT,
    DELETE,
    PATCH;

    /**
     * Checks if the method is safe (does not modify server state).
     */
    public boolean isSafe() {
        return this == GET;
    }

    /**
     * Checks if the method is idempotent.
     */
    public boolean isIdempotent() {
        return this == GET || this == PUT || this == DELETE;
    }

    /**
     * Checks if retry is allowed for this method.
     */
    public boolean isRetryable() {
        return this == GET || this == PUT;
    }

    /**
     * Converts string to HttpMethod safely.
     *
     * @param method string value (case-insensitive)
     * @return HttpMethod enum
     */
    public static HttpMethod fromString(String method) {
        try {
            return HttpMethod.valueOf(method.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid HTTP method: " + method);
        }
    }
}