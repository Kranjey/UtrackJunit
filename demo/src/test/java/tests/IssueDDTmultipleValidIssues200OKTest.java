package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class IssueDDTmultipleValidIssues200OKTest extends BaseTest{

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data-positive.csv", numLinesToSkip = 1)
    @DisplayName("POSITIVE: Multiple valid issues return 200 OK")
    void ddtmultipleValidIssues(String issueId) {
        Response response = (Response) RestAssured.given()
            .spec(CrudRequest.specGet)
            .baseUri(issueId);
            response.then().spec(CodeResponse.specResponse200);
    }
}
