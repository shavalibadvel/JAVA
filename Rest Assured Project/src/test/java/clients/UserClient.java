package clients;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.User;

import static io.restassured.RestAssured.given;

public final class UserClient {

    private static final String BASE = "";
    private static final String BY_ID = BASE + "/{id}";

    private UserClient() {}

    @Step("GET /users")
    public static Response getAll(RequestSpecification spec) {
        return given().spec(spec)
                .when()
                .get(BASE);
    }

    @Step("GET /users/{id} -> id={id}")
    public static Response getById(int id, RequestSpecification spec) {
        return given().spec(spec)
                .pathParam("id", id)
                .when()
                .get(BY_ID);
    }

    @Step("POST /users")
    public static Response create(User user, RequestSpecification spec) {
        return given().spec(spec)
                .body(user)
                .when()
                .post(BASE);
    }
    @Step("PUT /users/{id} -> id={id}")
    public static Response update(int id, User user, RequestSpecification spec) {
        return given().spec(spec)
                .pathParam("id", id)
                .body(user)
                .when()
                .put(BY_ID);
    }

    @Step("DELETE /users/{id} -> id={id}")
    public static Response delete(int id, RequestSpecification spec) {
        return given().spec(spec)
                .pathParam("id", id)
                .when()
                .delete(BY_ID);
    }
}