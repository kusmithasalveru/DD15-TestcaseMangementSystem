# TCM Backend — TDD & BDD Testing

## Overview

- **TDD**: JUnit 5 + Mockito unit tests for services (AuthService, TestCaseService, ExecutionService).
- **BDD**: Cucumber (Gherkin) feature files with step definitions using RestAssured against the running app (H2 in test).
- **Run BDD from API**: `POST /api/tests/run-bdd` triggers `mvn test -Dtest=CucumberTestRunner`, parses the Cucumber JSON report, saves results to `bdd_execution_results`, and returns a summary.

---

## Commands

### `mvn test`

- Runs **all** tests: JUnit unit tests (`*Test.java`, `*Tests.java`) and the Cucumber suite (`CucumberTestRunner`).
- Uses test resources: `src/test/resources/application.properties` (H2, in-memory).
- Generates:
  - **HTML report**: `target/cucumber-reports/cucumber-report.html`
  - **JSON report**: `target/cucumber-reports/cucumber-report.json` (or as configured in Surefire)
- Exit code: 0 if all tests pass, non-zero if any fail.

### `mvn verify`

- Runs the full build lifecycle up to and including the **verify** phase: `validate` → `compile` → `test` → `package` → `verify`.
- So it runs **tests** and then runs any **verification goals** (e.g. Checkstyle, failsafe for integration tests if configured).
- Use when you want to ensure the project not only compiles and tests pass, but also any post-build checks.

**Difference**: `mvn test` only runs tests and stops. `mvn verify` runs tests and then runs the verify phase (often used in CI for “full check”).

---

## Project Test Structure

```
src/test/java/com/tcm/backend
├── tdd/service
│   ├── AuthServiceTest.java
│   ├── TestCaseServiceTest.java
│   └── ExecutionServiceTest.java
├── bdd/runner
│   └── CucumberTestRunner.java
├── bdd/stepdefinitions
│   ├── BaseSteps.java
│   ├── LoginSteps.java
│   ├── TestCaseSteps.java
│   └── ExecutionSteps.java
└── bdd/config
    └── CucumberSpringConfig.java

src/test/resources
├── application.properties   # H2, JWT for tests
└── features
    ├── login.feature
    ├── testcase.feature
    ├── execution.feature
    └── report.feature
```

---

## Reporting

- **HTML Cucumber report**: `target/cucumber-reports/cucumber-report.html` (open in browser).
- **JSON Cucumber report**: `target/cucumber-reports/cucumber-report.json` (used by `POST /api/tests/run-bdd` to persist results).
- **Console**: Cucumber “pretty” plugin prints scenario steps in the console during `mvn test`.
- **Surefire**: JUnit XML under `target/surefire-reports/` for CI/IDE.

---

## API: Run BDD Tests

**Endpoint**: `POST /api/tests/run-bdd`  
**Auth**: Required (JWT).

**Behavior**:

1. Runs Cucumber via `mvn test -Dtest=CucumberTestRunner` (process).
2. Waits for completion (timeout 5 minutes).
3. Reads `target/cucumber-reports/cucumber-report.json`.
4. Parses scenarios and saves each to `bdd_execution_results`.
5. Returns summary JSON.

**Example response**:

```json
{
  "runId": "uuid",
  "totalScenarios": 10,
  "passed": 8,
  "failed": 2,
  "skipped": 0,
  "reportUrl": "/reports/cucumber-report.html",
  "scenarios": [
    { "scenarioName": "Successful login with valid credentials", "status": "PASSED", "executionTimeMs": 450 },
    { "scenarioName": "Login fails with invalid password", "status": "PASSED", "executionTimeMs": 120 }
  ]
}
```

---

## Frontend Integration

On **Execute Tests**:

- **Run BDD Tests** button calls `POST /api/tests/run-bdd` (with JWT).
- Shows total, passed, failed, skipped and per-scenario pass/fail badges.
- Report link points to `reportUrl` (e.g. `/reports/cucumber-report.html`).

API response format is as above; frontend uses `totalScenarios`, `passed`, `failed`, `skipped`, `reportUrl`, `scenarios`.
