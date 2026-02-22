Feature: Reports and Dashboard
  As a user I want to view reports and dashboard stats.

  Scenario: Get dashboard statistics
    Given the API is available
    And the user is authenticated
    When the user requests dashboard stats
    Then the dashboard stats response status should be 200
    And the response should contain totalTestCases
    And the response should contain passedCount
    And the response should contain failedCount
    And the response should contain pendingCount

  Scenario: Get report summary
    Given the API is available
    And the user is authenticated
    When the user requests report summary
    Then the report summary response status should be 200
    And the response should contain passRatePercent
    And the response should contain executionCount

  Scenario: Generate BDD report (Run BDD Tests)
    Given the API is available
    And the user is authenticated
    When the user triggers BDD test run
    Then the BDD run response status should be 200
    And the BDD run response should contain totalScenarios
    And the BDD run response should contain passed and failed counts
