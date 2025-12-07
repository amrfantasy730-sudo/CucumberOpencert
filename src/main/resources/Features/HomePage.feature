Feature: HomePage
Scenario Outline: Verify that existing product is found
Given User in home page
When user search for "<productName>" in the search bar
And click on search icon (or presses Enter)
Then user redirected to product search page

Examples:
| productName |
| MacBook     |

Scenario Outline: Verify search for non-existing product
Given User in home page
When user search for "<keyword>"
And click on search icon
Then user redirected to product search page from home "<expectedMessage>"


Examples:
| keyword  | expectedMessage    |
| MacBook  | MacBook                                              |
| XYZ123   | There is no product that matches the search criteria.|
| iPhone   | iPhone                                               |
| invalid  | There is no product that matches the search criteria.|
