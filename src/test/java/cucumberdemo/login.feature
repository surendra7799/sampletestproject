Feature: Login Functionality

Scenario: Login with valid credentials

Given User navigated to login page 
When User entered valid email "udayagiri1@gmail.com"
When User entered valid password "1234"
And Click on login button 
Then User able to login sucessfully


Scenario: Login with inavlid credentials

When User entered invalid email "udayagiri1@gmail.com"
When User entered valid password "1234"
And Click on login button 
Then User able to see error message

