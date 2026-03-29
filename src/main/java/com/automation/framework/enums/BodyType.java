package com.automation.framework.enums;

/**
 * REST request body types with content-type mapping.
 */
public enum BodyType {

    FORM_URL_ENCODED("application/x-www-form-urlencoded"),
    JSON("application/json"),
    MULTIPART_FORM_DATA("multipart/form-data");

    private final String contentType;

    BodyType(String contentType) {
        this.contentType = contentType;
    }

    /**
     * Returns content-type header value.
     */
    public String get() {
        return contentType;
    }

    /**
     * Checks if body type is multipart.
     */
    public boolean isMultipart() {
        return this == MULTIPART_FORM_DATA;
    }

    /**
     * Checks if body type is JSON.
     */
    public boolean isJson() {
        return this == JSON;
    }

    /**
     * Checks if body type is form-url-encoded.
     */
    public boolean isFormUrlEncoded() {
        return this == FORM_URL_ENCODED;
    }

    /**
     * Safe conversion from string.
     */
    public static BodyType fromString(String value) {
        for (BodyType type : values()) {
            if (type.contentType.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid BodyType: " + value);
    }
}