Feature: Catalog

  Background:
    Given User is on the login page
    When User enter username "standard_user" and password "secret_sauce"
    And User click on login button
    Then User should be redirected to the inventory page

  Scenario: Catalog page displays all products
    Then Catalog page should display title "Products" with 6 products

  Scenario: Add and remove product from Catalog page
    When User adds product "Sauce Labs Backpack" from catalog to the cart
    Then Catalog cart badge should show "1"
    And Product "Sauce Labs Backpack" button text should be "Remove"
    When User removes product "Sauce Labs Backpack" from catalog
    Then Catalog cart badge should not be displayed
    And Product "Sauce Labs Backpack" button text should be "Add to cart"

  Scenario: Sort products by price low to high and high to low
    When User sorts catalog products by "lohi"
    Then Catalog product prices should be sorted low to high
    When User sorts catalog products by "hilo"
    Then Catalog product prices should be sorted high to low

  Scenario: Sort products by name A to Z and Z to A
    When User sorts catalog products by "az"
    Then Catalog product names should be sorted A to Z
    When User sorts catalog products by "za"
    Then Catalog product names should be sorted Z to A

  Scenario: Open product details from Catalog page and navigate back
    When User opens product details for "Sauce Labs Backpack"
    Then Product details page should show name "Sauce Labs Backpack" and price "$29.99"
    When User clicks back to products
    Then User should be returned to the catalog page
