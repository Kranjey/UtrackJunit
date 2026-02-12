package tests;

import static io.restassured.RestAssured.expect;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoginInvalidToken401ErrorTest extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Invalid token returns 401 Unauthorized")
    void invalidTokenReturnsErrorResponse() {
        Response response = (Response) RestAssured
                .given()
                .spec(CrudRequest.specGet401);
                response.then().spec(CodeResponse.specResponse401);
    }
}
