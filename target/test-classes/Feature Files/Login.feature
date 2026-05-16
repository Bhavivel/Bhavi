@Login @Sanity
Feature: 

To validate login functionality of omr application

Background:
Given user enter omr application

@smoke @sanity
Scenario:


To validate login with invalid username and invalid password

When user enter invalid username and invalid password
And user click the login button
Then user should be in a invalid credential page

@smoke
Scenario:

To validate login with valid username and invalid password

When user enter valid username and invalid password 
And user click the login button
Then user should be in a invalid credential page