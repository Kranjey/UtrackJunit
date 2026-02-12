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

import Specs.GWT.GWTCrud;
import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import dto.ApiResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class IssueCheckingListOfIssues200OK extends BaseTest{
    GWTCrud rget = new GWTCrud();
    @Test
    @DisplayName("POSITIVE: Valid issue returns successful response")
    void validIssueReturnsApiResponse() throws JsonMappingException, JsonProcessingException {
         Response response = rget.rGet();
         response.then().spec(CodeResponse.specResponse200)
                .extract().response();
    }

}
