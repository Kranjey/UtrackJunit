package tests;

import static io.restassured.RestAssured.expect;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Login_InvalidToken_401Error_Test extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Invalid token returns 401 Unauthorized")
    void invalidTokenReturnsErrorResponse() {
        Response response = RestAssured
                .given()
                .spec(specInvalid)
                .when()
                .get("/api/issues/TASK-1/");
                response.then().spec(specResponse401)
                .extract().response();
    }
}
