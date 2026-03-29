package com.automation.test.actiondefinition.auth;

import com.automation.framework.enums.HttpMethod;
import com.automation.framework.http.ApiClient;
import com.automation.framework.http.RequestBuilder;
import com.automation.framework.model.request.auth.User;
import com.automation.framework.config.ConfigReader;
import com.automation.framework.core.TestContext;

import java.util.Map;

import static com.automation.framework.utils.parser.XmlReader.getUser;

/**
 * Actions related to authentication, like obtaining sessions.
 */
public class AuthAction {

    private final ApiClient client;
    private final TestContext context;

    /**
     * Constructs AuthActions with a given test context.
     *
     * @param context the test context
     */
    public AuthAction(TestContext context) {
        this.context = context;
        this.client = new ApiClient(context);
    }

    /**
     * Retrieves a session for the given user.
     *
     * @param userName the user type defined in Environment-Local.xml
     */
    public void getSession(String userName) {
        User user = getUser(userName);
        RequestBuilder builder = new RequestBuilder(context)
                .endpoint(ConfigReader.get("vault.api.auth"))
                .multiPart(Map.of("username", user.username(), "password", user.password()));
        client.send(builder, HttpMethod.POST);
        context.setSessionId(context.getSessionId());
    }
}