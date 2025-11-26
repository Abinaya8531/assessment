Feature: User Registration

Scenario: Register non indian user (USA)

Given Configure the chrome browser
When Launch the url koinBX
And User navigates to registrationpage
And User enter firstname
And User enter lastname
And User select country
And User enter mobile number
And User enters email 
And User enters password
And User enters confrim password
And user accepts terms and conditions
And User Click submit button
And  OTP page should be displayed

Then Close the page 

