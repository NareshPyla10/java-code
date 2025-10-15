Feature: Validating Sweets Page

  Scenario: Validating one time functionalities
    Given Launching the website
    When Navigating to sweet page
    And adding one item to the basket
    When Navigating to basket page
    Then filling the details and checkout

  Scenario: Adding multiple items
    Given Launching the website
    When Navigating to sweet page
    And Adding all the item to the basket
    When Navigating to basket page
    Then checking the count
    And filling the details and checkout
#    Then quit the browser