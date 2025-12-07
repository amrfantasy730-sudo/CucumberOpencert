Feature: Product search

Scenario: User clicks on a product and opens its page
Given User in home page
When user search for "Mac" in the search bar
And click on search icon (or presses Enter)
Then user redirected to product search page from search
  And verify that search result message is "Search - Mac"
And verify that product "MacBook" is visible in results



Scenario: Verify display control and filters in product search page
Given User in home page
When user search for "Mac" in the search bar
And click on search icon (or presses Enter)
Then user redirected to product search page
And verify that search result message is "Search- Mac"
Then verify that "Products meeting the search criteria" section is visible
And verify that display control options are visible