
Feature: Login

  Background: Login into the Website
    When User hit the URL
@Login
  Scenario: Verify Login with valid credentials
    Then Login page should be displayed
    And User enters the credentials
    And User hit the Login button
    Then User should be logged into the Website and Home screen should be displayed

  @Login
  Scenario: Login using excel data
    Given User enters login data from excel
    When User clicks on login button
    Then User should be logged in

