package Specs.Response;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class CodeResponse {
    public static ResponseSpecification specResponse200 = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

    public static ResponseSpecification specResponse201 = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();

    public static ResponseSpecification specResponse401 = new ResponseSpecBuilder()
                .expectStatusCode(401)
                .build();

    public static ResponseSpecification specResponse404 = new ResponseSpecBuilder()
                .expectStatusCode(404)
                .build();
}
