Feature: User Authentication (Login)
  As a user I want to login so that I can access the TCM application.

  Scenario: Successful login with valid credentials
    Given the API is available
    And a user exists with username "bdduser" and password "password123"
    When the user logs in with username "bdduser" and password "password123"
    Then the login response status should be 200
    And the response should contain a valid JWT token
    And the response should contain username "bdduser"

  Scenario: Login fails with invalid password
    Given the API is available
    And a user exists with username "bdduser" and password "password123"
    When the user logs in with username "bdduser" and password "wrongpassword"
    Then the login response status should be 401

  Scenario: Register new user and login
    Given the API is available
    When the user registers with username "newuser", password "password123", email "newuser@tcm.io"
    Then the registration response status should be 201
    When the user logs in with username "newuser" and password "password123"
    Then the login response status should be 200
