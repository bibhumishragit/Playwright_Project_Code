Feature: Navigation to Test
Scenario: Testing Navigation for first time
  When User navigate to home page
  Then Wait for the dashboard to be displayed
  |I Phone 12|
  |Samsung S25|
  |I Phone 13 Pro|
  |Samsung S25 ultra|
  Then User clicks Home icon