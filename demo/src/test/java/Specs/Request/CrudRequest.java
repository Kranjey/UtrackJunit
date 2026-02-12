package Specs.Request;

import static tests.BaseTest.projectId;

import Specs.Response.CodeResponse;
import dto.IssueRequest;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import tests.BaseTest;

public class CrudRequest {

static IssueRequest issue = new IssueRequest(
    BaseTest.projectId,
    "Задача без авторизации",
    "Должна быть отклонена сервером");

public static RequestSpecification specGet(){
    return AuthRequest.specAuth()
            .build();
}
                    
public static RequestSpecification specPost(){
    return AuthRequest.specAuth()
        .setBody(issue)
        .log(LogDetail.BODY)
        .build();
}

public static RequestSpecification specPost401(){
    return AuthRequest.specInvalid()
        .setBody(issue)
        .log(LogDetail.BODY)
        .build();
}

public static RequestSpecification specGet404(){
    return AuthRequest.specInvalid()
        .build();
}
}
