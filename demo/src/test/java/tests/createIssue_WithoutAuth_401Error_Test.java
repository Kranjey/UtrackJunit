package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class createIssue_WithoutAuth_401Error_Test extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssueWithoutAuth() {
        Response response = RestAssured.given()
                .spec(specInvalid)
                .when()
                .post("/api/issues");
                response.then().spec(specResponse401);
    }
}
