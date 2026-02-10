package tests;

import org.junit.jupiter.api.BeforeAll;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public abstract class UtrackTests {

    public static RequestSpecification spec;
    private static final String BASE_URL = System.getProperty("youtrack.url", "http://localhost:8080");
    private static final String TOKEN = System.getProperty("youtrack.token", "perm:YWRtaW4=.NDEtMA==.5qRv9Hf8c40OoEXbDW3SW8ySb75sIN");
    public static final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URL;
        spec = RestAssured.given()
                .header("Authorization", "Bearer " + TOKEN)
                .contentType("application/json")
                .accept("application/json");
    }

}