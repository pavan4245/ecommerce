Feature: Purchase the order from Ecommerce Website
Background:
Given i landed on login page
@Regression
Scenario Outline: positive Test for SubmitOrderTest
When logged in using <userid> and <pword>
Then "Incorrect email or password." msg to be displayed
Examples:
|    userid               |    pword    |
|pavan4245@gmail.com      |  Pavan@1234 |
|pavan424@gmail.com       |  Pavan@123  |