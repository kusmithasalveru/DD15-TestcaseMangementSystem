Feature: Test Execution
  As a tester I want to execute test cases and see results.

  Scenario: Run executions for test cases
    Given the API is available
    And the user is authenticated
    And at least one test case exists
    When the user runs executions for the first available test case
    Then the run execution response status should be 200
    And the response should contain execution results

  Scenario: Get execution history
    Given the API is available
    And the user is authenticated
    When the user requests execution history with limit 10
    Then the execution history response status should be 200
    And the response should be a list
