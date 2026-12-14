package clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.Product;

import static io.restassured.RestAssured.given;

// ProductClient.java
public final class ProductClient {
    private static final String BASE = "/products";

    public static Response create(Product product, RequestSpecification spec) {
        return given().spec(spec).body(product)
                .when().post(BASE);
    }

    public static Response getById(int id, RequestSpecification spec) {
        return given().spec(spec)
                .when().get(BASE + "/{id}", id);
    }

    public static Response update(int id, Product product,
                                  RequestSpecification spec) {
        return given().spec(spec).body(product)
                .when().put(BASE + "/{id}", id);
    }

    public static Response delete(int id, RequestSpecification spec) {
        return given().spec(spec)
                .when().delete(BASE + "/{id}", id);
    }
}
