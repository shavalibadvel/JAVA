package tests;

import auth.AuthClient;
import config.ConfigLoader;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class AuthenticationTestsClass {
    @Test
    @Tag("smoke")
    public void loginWithValidCredentialsReturnsTokenAndProfileAccessible() {
        String token = AuthClient.loginAndGetToken();
        given()
                .baseUri(ConfigLoader.baseUrl())
                .auth()
                .oauth2(token)
                .when()
                .get("auth/login")
                .then()
                .statusCode(200)
                .body("username", equalTo(ConfigLoader.loginUsername()));


    }

    @Test
    @Tag("smoke")
    public void loginWithWrongPasswordRejected() {
        given()
                .baseUri(ConfigLoader.baseUrl())
                .contentType(ContentType.JSON)
                .body(Map.of("username", "smoker007", "password", "wrongPassword"))
                .when()
                .post("auth/login")
                .then()
                .statusCode(anyOf(is(400), is(1)));

    }
    @Test
    public void protectedEndpointWithoutTokenReturns401() {
        given()
                .baseUri(ConfigLoader.baseUrl())
        .when()
                .post("auth/login")
        .then()
                .statusCode(401);

    }
}
