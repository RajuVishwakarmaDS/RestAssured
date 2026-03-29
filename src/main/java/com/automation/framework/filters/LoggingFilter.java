package com.automation.framework.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * RestAssured filter to log request and response details.
 */
public class LoggingFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    /**
     * Logs the HTTP request method, URI, headers, and body before execution,
     * then logs the response status and body after execution.
     *
     * @param requestSpec  the request specification
     * @param responseSpec the response specification
     * @param ctx          the filter context
     * @return the response
     */
    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        // ================================ Request Log =============================
        log.info("\n=========== REQUEST ============");
        log.info("Method: {}", requestSpec.getMethod());
        log.info("URI: {}", requestSpec.getURI());
        String body = requestSpec.getBody();
        log.info("Body:\n {}", body);

        // Execute request
        Response response = ctx.next(requestSpec, responseSpec);

        // ============================ RESPONSE LOG ==========================
        log.info("\n=========== RESPONSE ===========");
        log.info("Status Code: {}", response.getStatusCode());
        log.info("Body:\n {}", response.getBody().asPrettyString());
        return response;
    }
}