package base;

import config.ConfigLoader;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter; // Add this import
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;

import java.util.Set; // Add this import

public abstract class BaseApiTest {

    protected RequestSpecification requestSpec;

    @BeforeEach
    void setUpSpec() {
        // Create the Allure filter
        AllureRestAssured allureFilter = new AllureRestAssured();

        // Create a RequestLoggingFilter that masks the Authorization header
        RequestLoggingFilter loggingFilter = new RequestLoggingFilter(
                LogDetail.ALL,
                true,
                System.out,
                true,
                Set.of("Authorization") // <-- Masked header here
        );

        // Register both filters
        RestAssured.filters(allureFilter, loggingFilter);

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.baseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    // ... rest of your code
}