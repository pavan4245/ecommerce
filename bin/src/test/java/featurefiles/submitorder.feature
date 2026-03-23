Feature: Purchase the order from Ecommerce Website
Background:
Given i landed on login page
Scenario Outline: positive Test for SubmitOrderTest
Given logged in using <userid> and <pword>
When select <pname> and click add to cart
And checkout <pname> from cartpage 
And selecting the submit order
Then "Thankyou for the order." message is displayed on confirmationPage
Examples:
|    userid               |    pword    |  pname      |
|pavan4245@gmail.com      |  Pavan@123  | ZARA COAT 3 |
 
