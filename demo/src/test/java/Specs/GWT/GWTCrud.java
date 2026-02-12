package Specs.GWT;

import static tests.BaseTest.projectId;

import Specs.Request.AuthRequest;
import Specs.Request.CrudRequest;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GWTCrud {
    public Response rGet(){
        return RestAssured.given()
                    .spec(CrudRequest.specGet())
                    .when()
                    .get("/api/issues/");
    }

    public Response rPost(){
        return RestAssured.given()
                    .spec(CrudRequest.specPost())
                    .when()
                    .post("/api/issues/");
    }
    public Response rGet401(){
        return RestAssured.given()
                    .spec(CrudRequest.specGet())
                    .when()
                    .get("/api/issues/");
    }
    public Response rPost401(){
        return RestAssured.given()
                    .spec(CrudRequest.specPost401())
                    .when()
                    .post("/api/issues/");
                    
    }
    public Response rGet404(){
        return RestAssured.given()
                    .spec(CrudRequest.specGet404())
                    .when()
                    .get("/api/issues/INVALID");  
                    
    }

}
