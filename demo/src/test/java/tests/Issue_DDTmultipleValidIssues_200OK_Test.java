package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Issue_DDTmultipleValidIssues_200OK_Test extends BaseTest{

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data-positive.csv", numLinesToSkip = 1)
    @DisplayName("POSITIVE: Multiple valid issues return 200 OK")
    void BDDmultipleValidIssues(String issueId) {
        Response response = RestAssured.given()
            .spec(spec)
            .when()
            .get("/api/issues/" + issueId);
            response.then().spec(specResponse200);
    }
}
