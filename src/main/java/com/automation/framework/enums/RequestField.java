package com.automation.framework.enums;

/**
 * Common REST request field names.
 */
public enum RequestField {

    HOSTNAME("hostname");

    private final String key;

    RequestField(String key) {
        this.key = key;
    }

    /**
     * Returns field name.
     */
    public String get() {
        return key;
    }

    @Override
    public String toString() {
        return key;
    }
}