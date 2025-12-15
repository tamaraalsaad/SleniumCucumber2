Feature: Navigate to Demo Web Shop

  Scenario: User navigates to Books category
    Given I am on the Demo Web Shop homepage
    When I click on Books
    Then I should see the Books page


  Scenario Outline:User navigates to a product category
    Given  I am on the Demo Web Shop homepage
    When   I click on <category>
    Then I should see the page title <expectedTitle>

    Examples:
      | category          | expectedTitle     |
      | Books             | Books             |
      | Electronics       | Electronics       |
      | Apparel & Shoes   | Apparel & Shoes   |
      | Digital downloads | Digital downloads |
      | Jewelry           | Jewelry           |
      | Gift Cards        | Gift Cards        |