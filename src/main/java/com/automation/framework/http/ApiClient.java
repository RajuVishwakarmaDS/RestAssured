package com.automation.framework.http;

import com.automation.framework.enums.HttpMethod;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.framework.core.TestContext;

/**
 * API client responsible ONLY for executing requests.
 * Works with RequestBuilder for request construction.
 */
public class ApiClient {

    private final TestContext context;
    private static final int MAX_RETRIES = 3;
    private static final Logger log = LoggerFactory.getLogger(ApiClient.class);

    public ApiClient(TestContext context) {
        this.context = context;
    }

    /**
     * Executes request built via RequestBuilder
     */
    public void send(RequestBuilder builder, HttpMethod method) {
        RequestSpecification request = builder.build();
        String endpoint = builder.getEndpoint();

        Response response = executeWithRetry(request, method, endpoint);
        context.setResponse(response);
    }

    /**
     * Retry logic (only execution responsibility)
     */
    private Response executeWithRetry(RequestSpecification request, HttpMethod method, String endpoint) {

        int attempt = 0;
        Response response;

        while (true) {
            response = switch (method) {
                case GET -> request.when().get(endpoint);
                case POST -> request.when().post(endpoint);
                case PUT -> request.when().put(endpoint);
                case DELETE -> request.when().delete(endpoint);
                case PATCH -> request.when().patch(endpoint);
            };

            int statusCode = response.getStatusCode();

            // safer retry logic (avoid POST retries)
            boolean isRetryable = (method == HttpMethod.GET || method == HttpMethod.PUT);

            if (!isRetryable || statusCode < 500 || attempt >= MAX_RETRIES) {
                return response;
            }

            attempt++;

            long waitTime = attempt * 2000L;

            log.warn("Retry {}/{} for {} due to {}. Waiting {} ms. Response: {}", attempt, MAX_RETRIES, endpoint, statusCode, waitTime, response.getBody().asString());

            try {
                Thread.sleep(waitTime);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}