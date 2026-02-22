package com.tcm.backend.bdd.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Step definitions for testcase.feature.
 */
public class TestCaseSteps extends BaseSteps {

    private Response createResponse;
    private Response listResponse;
    private Response getByIdResponse;

    @Given("the user is authenticated")
    public void userIsAuthenticated() {
        if (getAuthToken() == null) {
            Response r = given().baseUri(baseUri()).contentType("application/json")
                    .body("{\"username\":\"bdduser\",\"password\":\"password123\"}")
                    .when().post("/api/auth/login");
            if (r.statusCode() == 200 && r.jsonPath().getString("token") != null) {
                setAuthToken(r.jsonPath().getString("token"));
            } else {
                given().baseUri(baseUri()).contentType("application/json")
                        .body("{\"username\":\"bdduser\",\"password\":\"password123\",\"email\":\"bdduser@tcm.io\",\"role\":\"TESTER\"}")
                        .when().post("/api/auth/register");
                r = given().baseUri(baseUri()).contentType("application/json")
                        .body("{\"username\":\"bdduser\",\"password\":\"password123\"}")
                        .when().post("/api/auth/login");
                if (r.statusCode() == 200) setAuthToken(r.jsonPath().getString("token"));
            }
        }
    }

    @When("the user creates a test case with title {string}, module {string}, priority {string}")
    public void userCreatesTestCase(String title, String module, String priority) {
        String body = """
                {"title":"%s","module":"%s","preconditions":"BDD test","steps":"Step 1","expectedResult":"OK","priority":"%s"}
                """.formatted(title, module, priority);
        createResponse = given().spec(givenAuth()).body(body).when().post("/api/testcases");
        if (createResponse.statusCode() == 201 && createResponse.jsonPath().get("id") != null) {
            setLastCreatedTestCaseId(createResponse.jsonPath().getLong("id"));
        }
    }

    @Then("the create test case response status should be {int}")
    public void createStatusShouldBe(int status) {
        createResponse.then().statusCode(status);
    }

    @And("the response should contain title {string}")
    public void responseContainsTitle(String title) {
        createResponse.then().body("title", equalTo(title));
    }

    @And("the response should contain status {string}")
    public void responseContainsStatus(String status) {
        createResponse.then().body("status", equalTo(status));
    }

    @When("the user requests all test cases")
    public void userRequestsAllTestCases() {
        listResponse = given().spec(givenAuth()).when().get("/api/testcases");
    }

    @Then("the get test cases response status should be {int}")
    public void getTestCasesStatus(int status) {
        listResponse.then().statusCode(status);
    }

    @And("the response should contain a list of test cases")
    public void responseContainsList() {
        listResponse.then().body("content", notNullValue());
    }

    @Given("a test case exists with title {string}")
    public void testCaseExists(String title) {
        userIsAuthenticated();
        userCreatesTestCase(title, "BDD", "MEDIUM");
    }

    @When("the user requests test case by id from last created")
    public void userRequestsTestCaseById() {
        Long id = getLastCreatedTestCaseId();
        getByIdResponse = given().spec(givenAuth()).when().get("/api/testcases/" + (id != null ? id : 1));
    }

    @Then("the get test case response status should be {int}")
    public void getByIdStatus(int status) {
        getByIdResponse.then().statusCode(status);
    }

    @And("the get by id response should contain title {string}")
    public void getByIdContainsTitle(String title) {
        getByIdResponse.then().body("title", equalTo(title));
    }
}
