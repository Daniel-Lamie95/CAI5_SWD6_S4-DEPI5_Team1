Feature: Cart

  Background:
    Given User is on the login page
    When User enter username: standard_user and password: secret_sauce
    And User click on login button
    Then User should be redirected to the inventory page

  Scenario: SMK_05 Added product and price match inside Cart page
    When User adds Sauce Labs Backpack to the cart
    And User opens the cart page
    Then Cart item name should be "Sauce Labs Backpack"
    And Cart item price should be "$29.99"
    And Cart item price should match the inventory price

  Scenario: SMK_06 Removing item from Cart clears item and badge
    Given User adds Sauce Labs Backpack to the cart
    And User opens the cart page
    When User removes the item from the cart
    Then Cart should be empty
    And Cart badge should not be displayed