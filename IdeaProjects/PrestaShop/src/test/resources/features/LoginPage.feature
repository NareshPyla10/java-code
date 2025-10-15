Feature: Validating login functionalities

  Scenario: Login with valid credentials
    Given Launching the website
    When Navigating to login page
    And passing valid credentials
    Then The menu page should be displayed

  Scenario: Login with Invalid credentials
    Given Launching the website
    When Navigating to login page
    And No credentials passing
    Then The menu page should be displayed