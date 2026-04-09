Feature: Login Functionality

Background: 
Given Open login page

Scenario: TC_001 Login with valid email and password
  
  When User enters login details 
  And Click Sign In
  Then User should login successfully
 
 Scenario Outline: TC_002 Login with invalid email and password
  
  When User enters invalid "<email>" and invalid "<password>" details 
  And Click Sign In
  Then User should get proper warning message
  Examples:
|email|password|
|kaliya.com|1213456|
|kalaio@@@gmail.com|000009|
|kalai@gmailcom|kdfhdkfh|

