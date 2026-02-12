package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.junit.jupiter.api.BeforeAll;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.config.ObjectMapperConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;

public abstract class BaseTest {
        
    public static String projectId = "TEST";
    public static String baseUrl;
    public static String token;
    public static String invalidToken = "invalid_token_xyz_12345"; 

    public static final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void setup() throws IOException {
        RestAssured.config = RestAssuredConfig.config().objectMapperConfig(
            new ObjectMapperConfig().jackson2ObjectMapperFactory((type, s) -> objectMapper)
        );

        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(fis);
        }
        baseUrl = properties.getProperty("youtrack.base.url");
        token = properties.getProperty("youtrack.token");

        if (baseUrl == null || token == null) {
            throw new IllegalStateException("Не удалось загрузить youtrack.base.url или youtrack.token из config.properties");
        }
    }
}