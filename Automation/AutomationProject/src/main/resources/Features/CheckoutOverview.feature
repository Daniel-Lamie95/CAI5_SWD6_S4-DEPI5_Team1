Feature: Checkout Overview
    Background:
        Given User is on the checkout overview page

    Scenario: Verify Checkout Overview Page
        Then User should see the checkout overview page with the correct items and prices

    Scenario: Complete Checkout Process
        When User clicks on the "Finish" button
        Then User should be redirected to the checkout complete page with a confirmation message