Feature: Registration Flow

  Scenario: Access the Account Page after successful registration
    Given the HomePage is accessed
    And user navigates to SignupLogin page
    And Signup form populated with valid data
    And Additional signup form populated on Signup Page
    When "Create Account" button is clicked
    Then Account Created keyword is visible to user

