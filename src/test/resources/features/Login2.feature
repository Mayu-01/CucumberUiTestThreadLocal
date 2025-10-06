Feature: Makemytrip login functionality

  Scenario: Verify the invalid login functionality
    Given User navigates to url
    When User enters login information
      | username | 12    |
      | password | <pwd> |
    When User clicks on login button
    Then User should be navigated to login page
