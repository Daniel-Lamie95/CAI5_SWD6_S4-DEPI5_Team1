Feature: Checkout Information Form Validation

  Background:
    Given the user is logged in and on the checkout step one page

  Scenario: Valid shipping information advances to checkout step two
    When the user enters first name "Gerges", last name "Nabil", and postal code "12588"
    And clicks the continue button
    Then the user should be redirected to the checkout step two page

  Scenario: Empty first name displays a validation error
    When the user enters first name "", last name "Nabil", and postal code "12588"
    And clicks the continue button
    Then an error message "Error: First Name is required" should be displayed
    And the user should remain on the checkout step one page