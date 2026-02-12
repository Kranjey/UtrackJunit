package Specs.Request;

import com.fasterxml.jackson.databind.JsonSerializable.Base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import tests.BaseTest;

public class AuthRequest extends BaseTest{

    public static RequestSpecBuilder specAuth(){
        return new RequestSpecBuilder()
                .setBaseUri(BaseTest.baseUrl)
                .addHeader("Authorization", "Bearer " + BaseTest.token)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON);
    }
    
        
    public static RequestSpecBuilder specInvalid(){
        return new RequestSpecBuilder()
                .setBaseUri(BaseTest.baseUrl)
                .addHeader("Authorization", "Bearer " + BaseTest.token)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON);
    }
}