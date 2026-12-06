
Feature: Session Management

  Scenario: Logout and prevent access to protected inventory page
    Given user is logged in to SauceDemo
    When user logs out
    Then user should be redirected to the login page
    When user opens the inventory page directly
    Then user should not access the inventory page
    And user should see the access denied message

  Scenario: Reset application state
    Given user is logged in to SauceDemo
    When user adds a product to the cart
    Then cart badge should show one item
    When user resets the application state
    Then cart badge should disappear
    And user should remain logged in
