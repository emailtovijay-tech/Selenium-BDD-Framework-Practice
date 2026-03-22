Feature: Dashboard

  Background: User is login into the Website
    When User hit the URL
    Then Login page should be displayed
    And User enters the credentials
    And User hit the Login button
    Then User should be logged into the Website and Home screen should be displayed

  Scenario: Verify user is able to Logout from the Website
    When User closes the dialog
    And User clicks on user icon
    And User clicks on Logout option
    Then User should get logged out from the Website