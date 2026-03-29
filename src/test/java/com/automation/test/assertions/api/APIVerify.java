package com.automation.test.assertions.api;

import com.automation.framework.enums.CommonExceptionType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import com.automation.framework.utils.parser.ResponseParser;
import com.automation.framework.core.TestContext;

/**
 * Assertion utility for validating API responses.
 * <p>
 * Provides fluent methods for status code and response body validations.
 */
public class APIVerify {

    private final TestContext context;
    private final Response response;

    /**
     * Initializes APIVerify with response from TestContext.
     *
     * @param context the test context containing the response
     * @throws IllegalStateException if response is null
     */
    public APIVerify(TestContext context) {
        this.context = context;
        this.response = context.getResponse();

        if (this.response == null) {
            throw new IllegalStateException(CommonExceptionType.NULL_RESPONSE.get());
        }
    }

    /**
     * Verifies the HTTP status code.
     *
     * @param expectedStatusCode expected status code
     * @return current APIVerify instance for chaining
     */
    public APIVerify statusCode(int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, CommonExceptionType.UNEXPECTED_STATUS_CODE.get());
        return this;
    }

    /**
     * Verifies that response body contains the given text.
     *
     * @param expectedText text expected in response body
     * @return current APIVerify instance for chaining
     */
    public APIVerify bodyContains(String expectedText) {
        Assert.assertTrue(new ResponseParser(context).getBodyAsString().contains(expectedText), CommonExceptionType.RESPONSE_BODY_DOES_NOT_CONTAIN.get() + expectedText);
        return this;
    }

    /**
     * Verifies a value at the given JSON path.
     *
     * @param path          JsonPath expression
     * @param expectedValue expected value at the path
     * @return current APIVerify instance for chaining
     */
    public APIVerify jsonPathEquals(String path, Object expectedValue) {
        Object actual = response.jsonPath().get(path);

        Assert.assertEquals(actual, expectedValue, CommonExceptionType.MISMATCH_AT_JSON_PATH.get() + path);
        return this;
    }

    /**
     * Verifies the schema of the last response.
     *
     * @param schemaPath location of the stored schema
     * @return Current ApiVerify instance for chaining.
     */
    public APIVerify validateSchema(String schemaPath) {
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath));
        return this;
    }
}