Feature: Login Functionality
  As a registered user
  I want to log in to the application
  So that I can access my account

  @Valid
  Scenario: Successful login with valid credentials
    Given user is on login page
    When user enter username "usernameValid"
    And user enters password "passwordValid"
    Then clicks login button
    And user should be redirected to homepage

  @InvalidLogin1
  Scenario: Unsuccessful login with invalid password
    Given user is on login page
    When user enter username "usernameValid"
    And user enters password "passwordInvalid"
    Then clicks login button
    Then validation message should be appear

  @InvalidLogin2
  Scenario: Unsuccessful login with invalid username
    Given user is on login page
    When user enter username "usernameInvalid"
    And user enters password "passwordValid"
    Then clicks login button
    Then validation message should be appear
