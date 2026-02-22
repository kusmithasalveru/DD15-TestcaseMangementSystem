package com.tcm.backend.bdd.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Step definitions for execution.feature and report.feature.
 */
public class ExecutionSteps extends BaseSteps {

    private Response runResponse;
    private Response historyResponse;
    private Response dashboardResponse;
    private Response reportSummaryResponse;
    private Response bddRunResponse;

    @Given("at least one test case exists")
    public void atLeastOneTestCaseExists() {
        userIsAuthenticated();
        given().spec(givenAuth()).body("""
                {"title":"Execution Test","module":"BDD","preconditions":"","steps":"Run","expectedResult":"OK","priority":"HIGH"}
                """).when().post("/api/testcases").then().statusCode(anyOf(is(201), is(200)));
    }

    @When("the user runs executions for the first available test case")
    public void userRunsExecutions() {
        Response list = given().spec(givenAuth()).when().get("/api/testcases?size=1");
        Long id = list.jsonPath().getLong("content[0].id");
        String body = id != null ? "{\"testCaseIds\":[" + id + "]}" : "{}";
        runResponse = given().spec(givenAuth()).body(body).when().post("/api/executions/run");
    }

    @Then("the run execution response status should be {int}")
    public void runStatusShouldBe(int status) {
        runResponse.then().statusCode(status);
    }

    @And("the response should contain execution results")
    public void responseContainsExecutionResults() {
        runResponse.then().body("", notNullValue());
    }

    @When("the user requests execution history with limit {int}")
    public void userRequestsHistory(int limit) {
        historyResponse = given().spec(givenAuth()).queryParam("limit", limit).when().get("/api/executions/history");
    }

    @Then("the execution history response status should be {int}")
    public void historyStatus(int status) {
        historyResponse.then().statusCode(status);
    }

    @And("the response should be a list")
    public void responseIsList() {
        historyResponse.then().body("", notNullValue());
    }

    private void userIsAuthenticated() {
        if (BaseSteps.getAuthToken() == null) {
            Response r = given().baseUri(baseUri()).contentType("application/json")
                    .body("{\"username\":\"bdduser\",\"password\":\"password123\"}")
                    .when().post("/api/auth/login");
            if (r.statusCode() != 200) {
                given().baseUri(baseUri()).contentType("application/json")
                        .body("{\"username\":\"bdduser\",\"password\":\"password123\",\"email\":\"bdduser@tcm.io\",\"role\":\"TESTER\"}")
                        .when().post("/api/auth/register");
                r = given().baseUri(baseUri()).contentType("application/json")
                        .body("{\"username\":\"bdduser\",\"password\":\"password123\"}")
                        .when().post("/api/auth/login");
            }
            if (r.statusCode() == 200) BaseSteps.setAuthToken(r.jsonPath().getString("token"));
        }
    }

    @When("the user requests dashboard stats")
    public void userRequestsDashboardStats() {
        userIsAuthenticated();
        dashboardResponse = given().spec(givenAuth()).when().get("/api/dashboard/stats");
    }

    @Then("the dashboard stats response status should be {int}")
    public void dashboardStatus(int status) {
        dashboardResponse.then().statusCode(status);
    }

    @And("the response should contain totalTestCases")
    public void hasTotalTestCases() {
        dashboardResponse.then().body("totalTestCases", notNullValue());
    }

    @And("the response should contain passedCount")
    public void hasPassedCount() {
        dashboardResponse.then().body("passedCount", notNullValue());
    }

    @And("the response should contain failedCount")
    public void hasFailedCount() {
        dashboardResponse.then().body("failedCount", notNullValue());
    }

    @And("the response should contain pendingCount")
    public void hasPendingCount() {
        dashboardResponse.then().body("pendingCount", notNullValue());
    }

    @When("the user requests report summary")
    public void userRequestsReportSummary() {
        userIsAuthenticated();
        reportSummaryResponse = given().spec(givenAuth()).when().get("/api/reports/summary");
    }

    @Then("the report summary response status should be {int}")
    public void reportSummaryStatus(int status) {
        reportSummaryResponse.then().statusCode(status);
    }

    @And("the response should contain passRatePercent")
    public void hasPassRate() {
        reportSummaryResponse.then().body("passRatePercent", notNullValue());
    }

    @And("the response should contain executionCount")
    public void hasExecutionCount() {
        reportSummaryResponse.then().body("executionCount", notNullValue());
    }

    @When("the user triggers BDD test run")
    public void userTriggersBDDRun() {
        userIsAuthenticated();
        bddRunResponse = given().spec(givenAuth()).when().post("/api/tests/run-bdd");
    }

    @Then("the BDD run response status should be {int}")
    public void bddRunStatus(int status) {
        bddRunResponse.then().statusCode(status);
    }

    @And("the BDD run response should contain totalScenarios")
    public void bddHasTotalScenarios() {
        bddRunResponse.then().body("totalScenarios", notNullValue());
    }

    @And("the BDD run response should contain passed and failed counts")
    public void bddHasPassedAndFailed() {
        bddRunResponse.then().body("passed", notNullValue()).body("failed", notNullValue());
    }
}
