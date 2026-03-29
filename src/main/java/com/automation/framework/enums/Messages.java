package com.automation.framework.enums;

/**
 * Common log and execution messages used across the framework.
 */
public enum Messages {

    RUNNING_TEST_ON_URL("Running tests on Base URL: {}");

    private final String template;

    Messages(String template) {
        this.template = template;
    }

    /**
     * Returns raw message template.
     */
    public String get() {
        return template;
    }

    /**
     * Formats message with arguments (useful for logs).
     */
    public String format(Object... args) {
        return String.format(template.replace("{}", "%s"), args);
    }
}