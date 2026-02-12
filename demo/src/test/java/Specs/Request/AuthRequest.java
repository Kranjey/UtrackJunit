package Specs.Request;

import com.fasterxml.jackson.databind.JsonSerializable.Base;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import tests.BaseTest;

public class AuthRequest extends BaseTest{

    static RequestSpecification specAuth = RestAssured.given()
                .basePath(BaseTest.baseUrl)
                .header("Authorization", "Bearer " + BaseTest.token)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
        
    static RequestSpecification specInvalid = RestAssured.given()
                .basePath(BaseTest.baseUrl)
                .header("Authorization", "Bearer " + BaseTest.invalidToken)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
}
