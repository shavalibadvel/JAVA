package tests;

import base.BaseApiTest;
import clients.ProductClient;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import models.Product;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

@Epic("API Automation")
@Feature("Product CRUD")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProductCrudTest extends BaseApiTest {

    private static int createdId;

    @Test
    @Order(1)
    @Description("POST /products/add creates a product and returns a schema-valid body")
    void createProductReturns201AndSchemaValidBody() {
        Product payload = Product.builder()
                .title("QA Framework Product")
                .price(49.99)
                .build();

        createdId = ProductClient.create(payload, requestSpec)
                .then()
                .statusCode(201)
                .body(matchesJsonSchemaInClasspath(
                        "schemas/product-response.schema.json"))
                .body("title", equalTo("QA Framework Product"))
                .body("price", equalTo(49.99f))
                .body("id", notNullValue())
                .extract().path("id");
    }

    @Test
    @Order(2)
    @Description("GET /products/:id reads the created product")
    void readCreatedProductReturnsPersistedFields() {
        ProductClient.getById(createdId, requestSpec)
                .then()
                .statusCode(200)
                .body("id", equalTo(createdId))
                .body("title", equalTo("QA Framework Product"));
    }

    @Test
    @Order(3)
    @Description("PUT /products/:id updates the product title")
    void updateProductReturns200AndChangedField() {
        Product update = Product.builder()
                .title("Updated Title")
                .build();

        ProductClient.update(createdId, update, requestSpec)
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Title"));
    }

    @Test
    @Order(4)
    @Description("DELETE /products/:id removes the product and subsequent GET returns 404")
    void deleteProductReturns200AndSubsequentGetReturns404() {
        ProductClient.delete(createdId, requestSpec)
                .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));

        ProductClient.getById(createdId, requestSpec)
                .then()
                .statusCode(404);
    }
}
