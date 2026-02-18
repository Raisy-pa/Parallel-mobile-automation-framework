Feature: Demo App

  Scenario: Login to the user and add value to
    Given app is launched
    When user taps Accessibility
    Then Click on the Login
    Then username and password as "bob@example.com" and 10203040 and login
    Then Click on the product
    Then Add the product into cart
    Then Verify the added product
