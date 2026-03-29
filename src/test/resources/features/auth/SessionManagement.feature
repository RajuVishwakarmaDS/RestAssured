Feature: Session Management

  Scenario: Retrieve session ID for automation_docuser
    Given the user has a session id for an "automation_admin" user
    Then user should get valid session