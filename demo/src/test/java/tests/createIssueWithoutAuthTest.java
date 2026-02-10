package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class createIssueWithoutAuthTest extends UtrackTests{
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssueWithoutAuth() {
        Response response = RestAssured.given()
                .header("Authorization", "Bearer" + "invalid_token_xyz_12345")
                .contentType("application/json")
                .accept("application/json")
                .when()
                .post("/api/issues")
                .then()
                .log().ifValidationFails()
                .statusCode(401)
                .extract().response();
        
        String body = response.getBody().asString().toLowerCase();
        assertTrue(body.contains("unauthorized") || body.contains("invalid token") || body.contains("401"),
                "Response should indicate unauthorized access: " + body);
    }
}
