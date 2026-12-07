Feature: Login Feature

  Background:
    Given User is on the login page

  Scenario: Valid Login
    When User enter username "standard_user" and password "secret_sauce"
    And User click on login button
    Then User should be redirected to the inventory page

  Scenario: Invalid Login
    When User enter username "invalid_user" and password "invalid_password"
    And User click on login button
    Then An error message "Epic sadface: Username and password do not match any user in this service" should be displayed


