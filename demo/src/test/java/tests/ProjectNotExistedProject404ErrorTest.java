package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProjectNotExistedProject404ErrorTest extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Non-existent project returns 404 Not Found")
    void nonExistentProjectReturnsNotFound() {
        Response response = (Response) RestAssured.given()
                .spec(CrudRequest.specGet404);
                response.then().spec(CodeResponse.specResponse404)
                .extract().response();
}
}
