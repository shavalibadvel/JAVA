package tests;

import base.BaseApiTest;
import clients.UserClient;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import models.User;
import org.junit.jupiter.api.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertAll;

@Epic("API Automation")
@Feature("User CRUD")
@Tag("api")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserCrudTest extends BaseApiTest {


       private static int createdUserId=12;

       @Test
    @Order(1)
    @DisplayName("Getting all users")
    void getAllUsers() {
           UserClient.getAll(requestSpec)
                    .then()
                    .statusCode(200)
                    .contentType("application/json")
                    .body(matchesJsonSchemaInClasspath("schemas/user-list.schema.json"))
                   .log().body();
       }

        @Test
        @Order(2)
        @Story("Create")
        @DisplayName("POST /users creates a user with 201 and a generated id")
        void createUser() {
            User payload = User.builder()
                    .first_name("Jackson2")
                    .last_name("Danger2")
                    .email("jackson.danger4@example.com")
                    .avatar("https://i.pravatar.cc/150?img=1")
                    .build();

            createdUserId = UserClient.create(payload, requestSpec)
                    .then()
                    .statusCode(201)
                    .contentType("application/json")
                    .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                    .extract().path("id");

            // Multi-assert: reports ALL failures, not just the first
            assertAll("created user",
                    () -> Assertions.assertTrue(createdUserId > 0, "id must be positive"),
                    () -> UserClient.getById(createdUserId, requestSpec)
                            .then()
                            .statusCode(200)
                            .body("first_name", equalTo("Jackson2"))
                            .body("last_name",  equalTo("Danger2"))
                            .body("email",      equalTo("jackson.danger4@example.com"))
                            .body("avatar",     equalTo("https://i.pravatar.cc/150?img=1"))
            );
        }

        @Test
        @Order(3)
        @Story("Update")
        @DisplayName("PUT /users/:id updates fields but keeps the id")
        void updateUser() {
            User update = User.builder()
                    .first_name("shavali")
                    .last_name("Doe")
                    .email("shavali.doe@example.com")
                    .build();

            UserClient.update(createdUserId, update, requestSpec)
                    .then()
                    .statusCode(200)
                    .contentType("application/json")
                    .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"))
                    .body("id",         equalTo(createdUserId))
                    .body("first_name", equalTo("shavali"))
                    .body("email",      equalTo("shavali.doe@example.com"));
        }

        @Test
        @Order(4)
        @Story("Delete")
        @DisplayName("DELETE /users/:id removes the user")
        void deleteUser() {
            UserClient.delete(createdUserId, requestSpec)
                    .then()
                    .statusCode(200)
                    .body("message", containsString(String.valueOf(createdUserId)));

            UserClient.getById(createdUserId, requestSpec)
                    .then()
                    .statusCode(404);
        }
    }

