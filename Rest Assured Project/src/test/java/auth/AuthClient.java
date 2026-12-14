package auth;

import config.ConfigLoader;
import io.restassured.http.ContentType;

import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.blankOrNullString;

public final class AuthClient {
    public static String loginAndGetToken(){
        return given()
                .baseUri(ConfigLoader.baseUrl())
                .contentType(ContentType.JSON)
                .body(Map.of(
                        "username",ConfigLoader.loginUsername(),
                        "password",ConfigLoader.loginPassword()))
              .when()
                .post("/auth/login")
              .then()
                .statusCode(200)
                .body("accessToken",(blankOrNullString()))
                .extract()
                .path("accessToken");

    }

}
