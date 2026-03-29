package com.automation.framework.http;

import io.restassured.specification.RequestSpecification;
import com.automation.framework.filters.SessionFilter;
import com.automation.framework.core.TestContext;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Builder class for constructing RestAssured requests.
 * <p>
 * Provides a fluent API to configure headers, params, body, and endpoint.
 */
public class RequestBuilder {

    private final RequestSpecification request;
    private String endpoint;

    /**
     * Initializes a new RequestBuilder instance.
     */
    public RequestBuilder(TestContext context) {
        this.request = given().filter(new SessionFilter(context));
    }

    /**
     * Sets the base URI.
     *
     * @param baseUri base URL
     * @return current builder instance
     */
    public RequestBuilder baseUri(String baseUri) {
        request.baseUri(baseUri);
        return this;
    }

    /**
     * Sets the endpoint.
     *
     * @param endpoint API endpoint
     * @return current builder instance
     */
    public RequestBuilder endpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    /**
     * Adds a single header.
     *
     * @param key   header name
     * @param value header value
     * @return current builder instance
     */
    public RequestBuilder header(String key, String value) {
        request.header(key, value);
        return this;
    }

    /**
     * Adds multiple headers.
     *
     * @param headers map of headers
     * @return current builder instance
     */
    public RequestBuilder headers(Map<String, String> headers) {
        if (headers != null) {
            request.headers(headers);
        }
        return this;
    }

    /**
     * Adds a query parameter.
     *
     * @param key   parameter name
     * @param value parameter value
     * @return current builder instance
     */
    public RequestBuilder queryParam(String key, Object value) {
        request.queryParam(key, value);
        return this;
    }

    /**
     * Adds multiple query parameters.
     *
     * @param params map of query parameters
     * @return current builder instance
     */
    public RequestBuilder queryParams(Map<String, ?> params) {
        if (params != null) {
            request.queryParams(params);
        }
        return this;
    }

    /**
     * Adds form parameters.
     *
     * @param map form parameters map
     * @return current builder instance
     */
    public RequestBuilder formParams(Map<String, ?> map) {
        if (map != null) {
            map.forEach(request::formParam);
        }
        return this;
    }

    /**
     * Adds multipart form data.
     *
     * @param map multipart data map
     * @return current builder instance
     */
    public RequestBuilder multiPart(Map<String, ?> map) {
        if (map != null) {
            map.forEach((key, value) -> {
                if (value != null) {
                    request.multiPart(key, value.toString());
                }
            });
        }
        return this;
    }

    /**
     * Sets request body.
     *
     * @param body request body
     * @return current builder instance
     */
    public RequestBuilder body(Object body) {
        request.body(body);
        return this;
    }

    /**
     * Sets content type.
     *
     * @param contentType content type value
     * @return current builder instance
     */
    public RequestBuilder contentType(String contentType) {
        request.contentType(contentType);
        return this;
    }

    /**
     * Builds and returns the request specification.
     *
     * @return RequestSpecification instance
     */
    public RequestSpecification build() {
        return request;
    }

    /**
     * Returns the configured endpoint.
     *
     * @return endpoint
     */
    public String getEndpoint() {
        return endpoint;
    }
}