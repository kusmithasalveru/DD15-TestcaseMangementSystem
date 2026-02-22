Feature: Test Case Management
  As a tester I want to create and manage test cases so that they are stored and retrievable.

  Scenario: Create new test case with valid details
    Given the API is available
    And the user is authenticated
    When the user creates a test case with title "BDD Login Test", module "Authentication", priority "HIGH"
    Then the create test case response status should be 201
    And the response should contain title "BDD Login Test"
    And the response should contain status "PENDING"

  Scenario: Get all test cases
    Given the API is available
    And the user is authenticated
    When the user requests all test cases
    Then the get test cases response status should be 200
    And the response should contain a list of test cases

  Scenario: Get test case by id
    Given the API is available
    And the user is authenticated
    And a test case exists with title "Get By Id Test"
    When the user requests test case by id from last created
    Then the get test case response status should be 200
    And the get by id response should contain title "Get By Id Test"
