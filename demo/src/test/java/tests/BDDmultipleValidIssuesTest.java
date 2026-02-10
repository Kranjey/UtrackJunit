package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import io.restassured.RestAssured;

public class BDDmultipleValidIssuesTest extends UtrackTests{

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
}
