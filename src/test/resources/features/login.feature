Feature: Login
  As a user I want to sign in to access the application

  @smoke
  Scenario: Successful login navigates to the home page
    Given I am on the login page
    When I enter the email "admin@primefit.coach" and the password "none123"
    Then I should see the home page
