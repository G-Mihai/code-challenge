Feature: Automation Example

  @Smoke
  Scenario: Search for "Amazon.co.uk" on Google
    Given I go to the Google search page
    When I input "Amazon.co.uk" in the search box
    And I click on the Google Search button
    Then The displayed results list contains "Amazon.co.uk"

  @Smoke
  Scenario: Navigate to Amazon.co.uk and find the first 5-star rating Java book
    Given I navigate to the "Amazon.co.uk" page
    When I search for "Java All-in-One For Dummies" book
    And I click on Amazon's search element
    Then I add the book to my basket