package tests;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import Specs.GWT.GWTCrud;
import Specs.Request.CrudRequest;
import Specs.Response.CodeResponse;
import dto.IssueRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class CreateIssueWithoutAuth401ErrorTest extends BaseTest{
    GWTCrud rpost401 = new GWTCrud();
    @Test
    @DisplayName("NEGATIVE: Create issue without Authorization")
    void createIssueWithoutAuth() {
        Response response = rpost401.rPost401();
         response.then().spec(CodeResponse.specResponse401);
    }
}
