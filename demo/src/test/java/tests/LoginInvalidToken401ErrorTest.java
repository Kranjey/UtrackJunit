package tests;

import static io.restassured.RestAssured.expect;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Specs.GWT.GWTCrud;
import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoginInvalidToken401ErrorTest extends BaseTest{
    GWTCrud rget401 = new GWTCrud();
    @Test
    @DisplayName("NEGATIVE: Invalid token returns 401 Unauthorized")
    void invalidTokenReturnsErrorResponse() {
         Response response = rget401.rGet401();
         response.then().spec(CodeResponse.specResponse401);
    }
}
