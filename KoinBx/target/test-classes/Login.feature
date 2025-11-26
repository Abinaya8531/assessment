Feature: Login functinoality

Scenario: Login with valid credentials

Given User is on login page
When Launch the url koinBX
And Click login button
And User enter login email
And User enter login password
And User click login
And User verification otp

And  User should navigate to dashboard

Then Close the tab

