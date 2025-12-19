Feature: searching for rain jackets on DuckDuckGo
  Scenario Outline: searching for rain jackets in different browser
    Given I open DuckDuckGo in "<browser>"
    When  I search for "rain_jackets"
    And I open a page from the search results
    Then I should see that the page is about rain jackets
    Examples:
      | browser |
      |chrome   |
      |firefox  |
      |edge     |