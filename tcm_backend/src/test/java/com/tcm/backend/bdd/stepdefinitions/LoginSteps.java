package com.tcm.backend.bdd.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Step definitions for login.feature.
 * Cucumber-Spring injects dependencies (e.g. local.server.port via BaseSteps) without @Component.
 */
public class LoginSteps extends BaseSteps {

    private Response loginResponse;
    private Response registerResponse;

    @Given("the API is available")
    public void theApiIsAvailable() {
        given().baseUri(baseUri()).contentType("application/json").body("{}")
                .when().post("/api/auth/login")
                .then().statusCode(anyOf(is(400), is(401), is(422)));
    }

    @Given("a user exists with username {string} and password {string}")
    public void aUserExists(String username, String password) {
        given().baseUri(baseUri()).contentType("application/json")
                .body("{\"username\":\"" + username + "\",\"password\":\"" + password + "\",\"email\":\"" + username + "@tcm.io\",\"role\":\"TESTER\"}")
                .when().post("/api/auth/register")
                .then().statusCode(anyOf(is(201), is(400)));
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsIn(String username, String password) {
        loginResponse = given().spec(givenAuth())
                .body("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}")
                .when().post("/api/auth/login");
    }

    @Then("the login response status should be {int}")
    public void loginStatusShouldBe(int status) {
        loginResponse.then().statusCode(status);
    }

    @And("the response should contain a valid JWT token")
    public void responseContainsToken() {
        loginResponse.then().body("token", notNullValue());
    }

    @And("the response should contain username {string}")
    public void responseContainsUsername(String username) {
        loginResponse.then().body("username", equalTo(username));
    }

    @When("the user registers with username {string}, password {string}, email {string}")
    public void theUserRegisters(String username, String password, String email) {
        registerResponse = given().spec(givenAuth())
                .body("{\"username\":\"" + username + "\",\"password\":\"" + password + "\",\"email\":\"" + email + "\",\"role\":\"TESTER\"}")
                .when().post("/api/auth/register");
    }

    @Then("the registration response status should be {int}")
    public void registrationStatusShouldBe(int status) {
        registerResponse.then().statusCode(status);
        if (status == 201 && registerResponse.jsonPath().getString("token") != null) {
            setAuthToken(registerResponse.jsonPath().getString("token"));
        }
    }
}
