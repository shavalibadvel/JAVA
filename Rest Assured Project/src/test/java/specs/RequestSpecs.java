package specs;


import config.ConfigLoader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecs {

    private RequestSpecs() {}

    /**
     * Base specification for User endpoints (unauthenticated).
     */
    public static RequestSpecification baseUserRequest() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigLoader.baseUrl())
                .setBasePath("")
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    /**
     * Authenticated specification for User endpoints.
     * Use this if your User API requires a Bearer token.
     */
    public static RequestSpecification authenticatedUserRequest(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseUserRequest())
                .setAuth(io.restassured.RestAssured.oauth2(token))
                .build();
    }
}
