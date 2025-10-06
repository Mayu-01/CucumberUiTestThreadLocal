Feature: Makemytrip login functionality

  Scenario: Verify the login functionality
    Given User navigates to url
    When User enters login information
      | username | 9966965384 |
      | password | <pwd>      |
    When User clicks on login button
    Then User should be navigated to login page
