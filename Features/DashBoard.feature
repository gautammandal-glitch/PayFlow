Feature: Dashboard

Background:
  Given the user is redirected to the "https://payflow-eosin-seven.vercel.app/" page

Scenario: Verify the Add Money functionality
  When the user clicks on the Add Money button
  Then Pay Flow Checkout should be displayed

Scenario: Verify the Open Market functionality
  When the user clicks on the Open Market button
  Then the Market page should be displayed


Scenario Outline: Verify payment method functionality
  When the user clicks on the Add Money button
  And the user selects the "<payment method>" payment method
  And the user enters all the required details for "<payment method>"
  And the user clicks on the Pay button in the Pay Flow Checkout
  Then Added amount to wallet should be displayed

Examples:
  | payment method |
  | UPI            |
  | Card           |
  | Net Banking    |
  | Wallet         |
