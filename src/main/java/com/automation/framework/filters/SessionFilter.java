package com.automation.framework.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import com.automation.framework.core.TestContext;

/**
 * RestAssured filter to automatically add session ID to requests.
 */
public class SessionFilter implements Filter {

    private final TestContext context;

    /**
     * Initializes SessionFilter with TestContext.
     *
     * @param context the test context containing session details
     */
    public SessionFilter(TestContext context) {
        this.context = context;
    }

    /**
     * Adds Authorization header with session ID if available.
     *
     * @param requestSpec  the request specification
     * @param responseSpec the response specification
     * @param ctx          the filter context
     * @return the response after request execution
     */
    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        String session = context.getSessionId();

        if (session != null) {
            requestSpec.header("Authorization", session);
        }

        return ctx.next(requestSpec, responseSpec);
    }
}