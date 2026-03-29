package com.automation.framework.enums;

public enum CommonExceptionType {
    HOST_NAME_NOT_PROVIDED("Hostname is missing. Pass via -Dhostname or config.properties"),
    FORM_URL_ENCODED_REQUIRES_MAP_DATA("FORM_URL_ENCODED requires Map<String, ?> but got: "),
    NULL_RESPONSE("Response is null. Did you forget to call API?"),
    UNEXPECTED_STATUS_CODE("Unexpected status code"),
    RESPONSE_BODY_DOES_NOT_CONTAIN("Response body does not contain: "),
    MISMATCH_AT_JSON_PATH("Mismatch at json path: "),
    ENDPOINT_PROPERTY_NOT_FOUND("endpoints.properties not found in classpath"),
    FAILED_LOAD_CONFIG("Failed to load config.properties"),
    XML_FILE_NOT_FOUND("XML file not found in classpath: "),
    XML_PARSER_CONFIGURATION_ISSUE_WHILE_READING("XML parser configuration error while reading: "),
    INVALID_XML_FORMAT("Invalid XML format in file: "),
    IO_ERROR_WHILE_READING_XML("I/O error while reading XML file: "),
    USER_NOT_FOUND_IN_XML("User not found in XML for type: ");

    private final String value;

    CommonExceptionType(String value) {
        this.value = value;
    }

    /**
     * Returns the exception message associated with this type.
     *
     * @return the exception message
     */
    public String get() {
        return value;
    }
}
