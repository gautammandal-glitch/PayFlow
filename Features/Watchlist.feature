Feature: Watchlist

Background:
Given the user is redirected to the "https://payflow-eosin-seven.vercel.app/" page

Scenario: Verify the functionality of removing a stock from the Watchlist
Given the user clicks the Watchlist icon for the first company in the Market section
And the user clicks on Watchlist Categories
When the user clicks the Watchlist icon to remove the stock from the Watchlist
Then the "Removed from Watchlist" message should be displayed