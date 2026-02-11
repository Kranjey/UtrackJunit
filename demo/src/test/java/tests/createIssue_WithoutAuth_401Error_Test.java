package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dto.IssueRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class createIssue_WithoutAuth_401Error_Test extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssueWithoutAuth() {
       IssueRequest issue = new IssueRequest(
        BaseTest.projectId,
        "Задача без авторизации",
        "Должна быть отклонена сервером");
        Response response = RestAssured.given()
                .body(issue)
                .spec(specInvalid)
                .when()
                .post("/api/issues");
                response.then().spec(specResponse401);
    }
}
