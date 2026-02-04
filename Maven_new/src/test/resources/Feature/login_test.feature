Feature: test login functionality
	Scenario Outline: Check login is successful with the browser
	Given browser is open
	And user is on login feature
	When user enters <username> and <password>
	And user clicks on login
	Then user is navigated to home page
	
	Examples:
	
	| username |password|
	| vls|1234|
	| ram|2345|
	