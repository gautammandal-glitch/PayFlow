Feature: Market

Background:
Given the user is redirected to the "https://payflow-eosin-seven.vercel.app/" page


Scenario: Verify the search functionality in the Market section
Given the user clicks on Market Categories
When the user searches for "ONGC" in the search module
Then ONGC should be displayed in the search results

Scenario: Verify the Buy functionality in the Market section
Given the user clicks on Market Categories
When the user clicks on Buy for the first displayed company
Then the order Confirmation popup should be displayed with the button "Confirm Buy" in it


Scenario: Verify the Place Pending Buy functionality in the Market section
Given the user clicks on Market Categories
And the user clicks on Buy for the first displayed company
When the user clicks on Confirm Buy button in the order completion popup
Then the message stock purchased should be displayed

Scenario: Verify the Watchlist functionality in the Market section
Given the user clicks on Market Categories
When the user clicks on the Watchlist icon for the first displayed company
Then the message Added to Watchlist should be displayed
