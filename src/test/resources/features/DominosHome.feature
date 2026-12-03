Feature: Domino's Home Page Verification

  Scenario: Open Domino's home page and close browser
    Given I launch the Chrome browser
    When I navigate to the Domino's home page
    Then I verify the page title is displayed
    And I close the browser

  @ClickableLinks
  Scenario: Print all clickable links on the Domino's home page
    Given I am on the Domino's home page
    When I collect all clickable links on the home page
    Then I print all clickable links to the console
    
   @OrderNewLaunch
  Scenario Outline: Order a featured item from a menu category
    Given I open the Domino's main website
    When I click on OUR MENU in the header
    And I select the "<category>" category
    And I view the item "<item>"
    And I click Order Now for "<item>"

    Examples:
      | category     | item                           |
      | New Launches | Cheese Volcano Peppy Paneer    |