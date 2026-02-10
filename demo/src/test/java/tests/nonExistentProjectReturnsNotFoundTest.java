package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class nonExistentProjectReturnsNotFoundTest extends UtrackTests{
    @Test
    @DisplayName("NEGATIVE: Non-existent project returns 404 Not Found")
    void nonExistentProjectReturnsNotFound() {
        Response response = RestAssured.given()
                .spec(spec)
                .when()
                .get("/api/admin/projects/NONEXISTENT-PROJECT-999/extensionEndpoints/")
                .then()
                .statusCode(404)
                .extract().response();
        
        // Проверяем текст ответа вместо десериализации
        String body = response.getBody().asString().toLowerCase();
        assertTrue(body.contains("not found") || body.contains("404") || body.contains("project") || body.contains("does not exist"),
                "Response should indicate not found: " + body);
    }
}
