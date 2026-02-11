package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Project_NotExistedProject_404Error_Test extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Non-existent project returns 404 Not Found")
    void nonExistentProjectReturnsNotFound() {
        Response response = RestAssured.given()
                .spec(spec)
                .when()
                .get("/api/admin/projects/NONEXISTENT-PROJECT-999/extensionEndpoints/");
                response.then().spec(specResponse404)
                .extract().response();
}
}
