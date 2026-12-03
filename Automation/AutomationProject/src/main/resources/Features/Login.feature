Feature: Login Feature

  Scenario: Valid Login
    Given User is on the login page
    When User enter username: standard_user and password: secret_sauce
    And User click on login button
    Then User should be redirected to the inventory page
