package com.automation.framework.core;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

/**
 * Holds test-level request, response, and arbitrary data for a scenario.
 */
public class TestContext {
    private Response response;
    private RequestSpecification request;
    private String sessionId;

    private final Map<String, Object> data = new HashMap<>();

    // ================================ Request/ Response =============================
    /**
     * Returns the current request specification.
     */
    public RequestSpecification getRequest() {
        return request;
    }

    /**
     * Sets the request specification.
     */
    public void setRequest(RequestSpecification request) {
        this.request = request;
    }

    /**
     * Returns the last response received.
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Stores the response.
     */
    public void setResponse(Response response) {
        this.response = response;
    }

    // ================================ Test Data Storage ===========================
    /**
     * Retrieves a value from the test data map.
     *
     * @param key the data key
     * @param <T> expected type of the value
     * @return the value associated with the key
     */
    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) data.get(key);
    }

    /**
     * Stores a value in the test data map.
     *
     * @param key   the data key
     * @param value the value to store
     */
    public void set(String key, Object value) {
        data.put(key, value);
    }

    /**
     * Method to fetch session ID
     * @return session ID for a user.
     */
    public String getSessionId() {
        return sessionId;
    }

    /**
     * Method to set session ID for a particular user.
     * @param sessionId Session ID fetch from the auth response.
     */
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}