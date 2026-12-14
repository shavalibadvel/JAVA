package tests;


import base.BaseApiTest;
import clients.ProductClient;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static java.util.function.Predicate.not;
import static org.hamcrest.text.IsBlankString.blankOrNullString;

@Epic("API Automation")
@Feature("Product Negative Cases")
class NegativeProductTest extends BaseApiTest {

    @Test
    @Description("GET /products/:id with an unknown ID returns 404 and a schema-valid error body")
    void getProductWithUnknownIdReturns404() {
        ProductClient.getById(999_999, requestSpec)
                .then()
                .statusCode(404)
                .body(matchesJsonSchemaInClasspath(
                        "schemas/error-response.schema.json"))
                .body("message", (blankOrNullString()));
    }

    @ParameterizedTest(name = "POST /products/add with invalid body: {0}")
    @CsvSource(delimiter = '|', value = {
            "missing-title  | { \"price\": 10.0 }             | 400",
            "negative-price | { \"title\": \"x\", \"price\": -1 } | 400",
            "empty-body     | {}                              | 400"
    })
    @Description("Invalid product payloads are rejected with 400")
    void createProductWithInvalidBodyReturns400(String caseName,
                                                String body,
                                                int expectedStatus) {
        given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("/products/add")
                .then()
                .statusCode(expectedStatus);
    }
}
