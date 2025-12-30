Feature: OrangeHRM contains Home page scenarios.


Background:
Given User is on Login page.
When User enters valid username "Admin" and valid passoword "admin123"
And User clicks on Login button.
Then Home page should be displayed.

Scenario: Search button should be displayed on leave page.
When User clicks on Leave button.
Then Search button should be displayed.
And Search button should be enabled.


Scenario: logout link should be displayed.
When user clicks on User Image.
Then Logout link should be displayed.
