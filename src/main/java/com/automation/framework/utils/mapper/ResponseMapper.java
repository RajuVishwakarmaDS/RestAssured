package com.automation.framework.utils.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import com.automation.framework.core.TestContext;

/**
 * Utility class to map API responses to POJO objects.
 */
public class ResponseMapper {

    private final Response response;
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Initializes mapper using response from TestContext.
     *
     * @param context the test context containing the response
     * @throws IllegalStateException if response is null
     */
    public ResponseMapper(TestContext context) {
        this.response = context.getResponse();
    }

    /**
     * Creates a ResponseMapper instance from TestContext.
     *
     * @param context the test context
     * @return ResponseMapper instance
     */
    public static ResponseMapper from(TestContext context) {
        return new ResponseMapper(context);
    }

    /**
     * Maps full response body to the given POJO class.
     *
     * @param clazz target class type
     * @param <T>   type of the POJO
     * @return mapped object
     */
    public <T> T as(Class<T> clazz) {
        try {
            return mapper.readValue(response.asString(), clazz);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to map response to " + clazz.getSimpleName(), e
            );
        }
    }
}