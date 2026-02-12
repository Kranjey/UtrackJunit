package tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static tests.BaseTest.objectMapper;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import dto.ApiResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class IssueCheckingListOfIssues200OK extends BaseTest{
    // =============== ПОЗИТИВНЫЕ ТЕСТЫ ===============
    @Test
    @DisplayName("POSITIVE: Valid issue returns successful response")
    void validIssueReturnsApiResponse() throws JsonMappingException, JsonProcessingException {
        
        Response response = (Response) RestAssured.given()
                .spec(CrudRequest.specGet);
                response.then().spec(CodeResponse.specResponse200)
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

}
