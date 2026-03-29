package com.automation.framework.utils.parser;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import com.automation.framework.core.TestContext;

/**
 * Utility class for parsing and extracting values from API responses.
 */
public class ResponseParser {

    private final Response response;
    private final JsonPath jsonPath;

    /**
     * Initializes parser using response from TestContext.
     *
     * @param context the test context containing the response
     * @throws IllegalStateException if response is null
     */
    public ResponseParser(TestContext context) {
        this.response = context.getResponse();
        this.jsonPath = response.jsonPath();
    }

    /**
     * Extracts a String value using JsonPath.
     *
     * @param path JsonPath expression
     * @return extracted String value
     */
    public String getAsString(String path) {
        return jsonPath.getString(path);
    }

    /**
     * Extracts an int value using JsonPath.
     *
     * @param path JsonPath expression
     * @return extracted int value
     */
    public int getAsInt(String path) {
        return jsonPath.getInt(path);
    }

    /**
     * Extracts a value of any type using JsonPath.
     *
     * @param path JsonPath expression
     * @param <T>  expected return type
     * @return extracted value
     */
    public <T> T get(String path) {
        return jsonPath.get(path);
    }

    /**
     * Returns the full response body as a String.
     *
     * @return response body
     */
    public String getBodyAsString() {
        return response.getBody().asString();
    }
}