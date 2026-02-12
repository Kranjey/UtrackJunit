package Specs.Request;

import static tests.BaseTest.projectId;

import Specs.Response.CodeResponse;
import dto.IssueRequest;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import tests.BaseTest;

public class CrudRequest {

static IssueRequest issue = new IssueRequest(
    BaseTest.projectId,
    "Задача без авторизации",
    "Должна быть отклонена сервером");

public static RequestSpecification specGet = RestAssured.given()
                    .spec(AuthRequest.specAuth)
                    .baseUri("/api/issues/");

public static RequestSpecification specPost = RestAssured.given()
                      .body(issue)
                      .spec(AuthRequest.specAuth)
                      .baseUri("/api/issues/");

public static RequestSpecification specPut = RestAssured.given()
                     .body(issue)
                     .spec(AuthRequest.specAuth)
                     .baseUri("/api/issues/" + projectId);

public static RequestSpecification specGet401 = RestAssured.given()
                    .spec(AuthRequest.specInvalid)
                    .baseUri("/api/issues/");

public static RequestSpecification specGet404 = RestAssured.given()
                    .spec(AuthRequest.specInvalid)
                    .baseUri("/api/issues/");
}
