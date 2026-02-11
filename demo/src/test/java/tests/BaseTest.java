package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.junit.jupiter.api.BeforeAll;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public abstract class BaseTest {

    public static RequestSpecification spec;
    public static RequestSpecification specInvalid;
    public static ResponseSpecification specResponse200;
    public static ResponseSpecification specResponse401;
    public static ResponseSpecification specResponse404;
    public static String projectId = "TEST";
    public static final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void setup() throws IOException {

        // Настройка RestAssured на использование нашего ObjectMapper
        RestAssured.config = RestAssuredConfig.config().objectMapperConfig(
            new ObjectMapperConfig().jackson2ObjectMapperFactory((type, s) -> objectMapper)
        );

        // Загрузка конфигурации
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(fis);
        }
        String baseUrl = properties.getProperty("youtrack.base.url");
        String token = properties.getProperty("youtrack.token");
        String invalidToken = "invalid_token_xyz_12345";

        // Request Specification
        spec = RestAssured.given()
                .basePath(baseUrl)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
        
        specInvalid = RestAssured.given()
                .basePath(baseUrl)
                .header("Authorization", "Bearer " + invalidToken)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
        

        // Response Specifications
        specResponse200 = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

        specResponse401 = new ResponseSpecBuilder()
                .expectStatusCode(401)
                .build();

        specResponse404 = new ResponseSpecBuilder()
                .expectStatusCode(404)
                .build();
    }
}