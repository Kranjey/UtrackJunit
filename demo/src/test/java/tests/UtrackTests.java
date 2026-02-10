package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import dto.ApiResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UtrackTests {

    private static RequestSpecification spec;
    private static final String BASE_URL = System.getProperty("youtrack.url", "http://localhost:8080");
    private static final String TOKEN = System.getProperty("youtrack.token", "perm:YWRtaW4=.NDEtMA==.5qRv9Hf8c40OoEXbDW3SW8ySb75sIN");
    private static final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URL;
        spec = RestAssured.given()
                .header("Authorization", "Bearer " + TOKEN)
                .contentType("application/json")
                .accept("application/json");
    }

    // =============== ПОЗИТИВНЫЕ ТЕСТЫ ===============
    @Test
    @DisplayName("POSITIVE: Valid issue returns successful response")
    void validIssueReturnsApiResponse() throws JsonMappingException, JsonProcessingException {
        
        Response response = RestAssured.given()
                .spec(spec)
                .when()
                .get("/api/issues/")
                .then()
                .statusCode(200)
                .extract().response();
        
        String responseBody = response.getBody().asString();
        if (responseBody.trim().startsWith("[")) {
            List<ApiResponse> list = objectMapper.readValue(responseBody, new TypeReference<List<ApiResponse>>() {});
            assertFalse(list.isEmpty(), "Response array must not be empty");
            ApiResponse dto = list.get(0);
            assertNotNull(dto.getId(), "ID must be present");
            if (dto.getMetadata() != null) {
                assertTrue(dto.getMetadata().isSuccess(), "Processing should be successful if metadata exists");
            }
        } 
        else {
            ApiResponse dto = objectMapper.readValue(responseBody, ApiResponse.class);
            assertNotNull(dto.getId(), "ID must be present");
            if (dto.getMetadata() != null) {
                assertTrue(dto.getMetadata().isSuccess(), "Processing should be successful if metadata exists");
            }
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data-positive.csv", numLinesToSkip = 1)
    @DisplayName("POSITIVE: Multiple valid issues return 200 OK")
    void BDDmultipleValidIssues(String issueId) {
        RestAssured.given()
            .spec(spec)
            .when()
            .get("/api/issues/" + issueId)
            .then()
            .log().ifValidationFails()
            .statusCode(200);
    }

    // =============== НЕГАТИВНЫЕ ТЕСТЫ ===============
    @Test
    @DisplayName("NEGATIVE: Invalid token returns 401 Unauthorized")
    void invalidTokenReturnsErrorResponse() {
        Response response = RestAssured.given()
                .header("Authorization", "Bearer" + "invalid_token_xyz_12345")
                .contentType("application/json")
                .accept("application/json")
                .when()
                .get("/api/issues/TASK-1/")
                .then()
                .statusCode(401)
                .extract().response();
        
        String body = response.getBody().asString().toLowerCase();
        assertTrue(body.contains("unauthorized") || body.contains("invalid token") || body.contains("401"),
                "Response should indicate unauthorized access: " + body);
    }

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
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssue() {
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