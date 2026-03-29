package com.automation.test.action.auth;

import com.automation.test.actiondefinition.auth.AuthAction;
import com.automation.test.assertions.api.APIVerify;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import com.automation.framework.model.response.AuthResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.automation.framework.utils.mapper.ResponseMapper;
import com.automation.framework.core.TestContext;

/**
 * Cucumber step definitions for authentication-related actions.
 */
public class AuthSteps {

    private static final Logger log = LoggerFactory.getLogger(AuthSteps.class);

    private final AuthAction authActions;
    private final TestContext context;

    /**
     * Constructs AuthSteps with a given test context.
     *
     * @param context the test context
     */
    public AuthSteps(TestContext context) {
        this.authActions = new AuthAction(context);
        this.context = context;
    }

    /**
     * Step definition to get a session ID for a specific user type.
     *
     * @param userName the type of user defined in Environment-Local.xml
     */
    @Given("the user has a session id for an {string} user")
    public void getSessionIdForGivenUser(String userName) {
        authActions.getSession(userName);
    }

    @Then("user should get valid session")
    public void validateSession() {
        new APIVerify(context).statusCode(200)
                .jsonPathEquals("responseStatus", "SUCCESS");
        AuthResponse user = ResponseMapper.from(context).as(AuthResponse.class);
        context.set("sessionId", user.sessionId());
        log.info("Sesssion ID generated: {}", user.sessionId());
    }
}