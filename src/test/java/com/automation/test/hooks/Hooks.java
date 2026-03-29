package com.automation.test.hooks;

import com.automation.framework.core.TestContext;
import com.automation.framework.enums.CommonExceptionType;
import com.automation.framework.enums.Messages;
import com.automation.framework.enums.RequestField;
import com.automation.framework.exceptions.CommonException;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;
import org.slf4j.Logger;
import com.automation.framework.config.ConfigReader;
import com.automation.framework.filters.LoggingFilter;
import org.slf4j.LoggerFactory;

/**
 * Cucumber hooks for test setup and teardown.
 * <p>
 * Sets RestAssured base URI and logging before tests, and resets RestAssured after tests.
 */
public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private static final LoggingFilter LOGGING_FILTER = new LoggingFilter();

    private final TestContext context;

    /**
     * Constructs Hooks with a TestContext.
     *
     * @param context the test context
     */
    public Hooks(TestContext context) {
        this.context = context;
    }

    /**
     * Runs before each scenario.
     * <p>
     * Sets RestAssured base URI from system property or config, and applies logging filter.
     *
     * @throws CommonException if base URI is not provided
     */
    @Before
    public void setUp() {
        String key = RequestField.HOSTNAME.get();

        String baseUrl = System.getProperty(key, ConfigReader.get(key));

        if (baseUrl == null || baseUrl.isBlank()) {
            throw new CommonException(
                    CommonExceptionType.HOST_NAME_NOT_PROVIDED.get()
            );
        }

        log.info(Messages.RUNNING_TEST_ON_URL.get(), baseUrl);

        RestAssured.baseURI = baseUrl;
        RestAssured.replaceFiltersWith(LOGGING_FILTER);
    }

    /**
     * Runs after each scenario.
     * <p>
     * Resets RestAssured configuration to default.
     */
    @After
    public void tearDown() {
        RestAssured.reset();
    }
}