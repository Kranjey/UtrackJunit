package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import dto.IssueRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CreateIssueWithoutAuth401ErrorTest extends BaseTest{
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssueWithoutAuth() {
        Response response = (Response) RestAssured.given()
                .spec(CrudRequest.specPost);
    }
}
