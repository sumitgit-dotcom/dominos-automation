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