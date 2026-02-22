package com.tcm.backend.bdd.stepdefinitions;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.springframework.beans.factory.annotation.Value;

/**
 * Base for step definitions: sets RestAssured base URI and stores auth token.
 * Concrete step definition classes are @Component so Spring injects @Value into
 * this base.
 */
public abstract class BaseSteps {

    @Value("${local.server.port}")
    private int port;

    private static String authToken;
    private static Long lastCreatedTestCaseId;

    protected String baseUri() {
        return "http://localhost:" + port;
    }

    protected RequestSpecification givenAuth() {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(baseUri())
                .setContentType(ContentType.JSON);
        if (authToken != null) {
            builder.addHeader("Authorization", "Bearer " + authToken);
        }
        return builder.build();
    }

    protected static void setAuthToken(String token) {
        authToken = token;
    }

    protected static String getAuthToken() {
        return authToken;
    }

    protected static void setLastCreatedTestCaseId(Long id) {
        lastCreatedTestCaseId = id;
    }

    protected static Long getLastCreatedTestCaseId() {
        return lastCreatedTestCaseId;
    }
}
