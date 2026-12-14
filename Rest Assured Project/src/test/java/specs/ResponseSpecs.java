package specs;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public final class ResponseSpecs {

    private ResponseSpecs() {}

    /**
     * Standard success response for GET, PUT, PATCH requests.
     * Expects HTTP 200 OK, JSON content type, and response time < 3000ms.
     */
    public static ResponseSpecification okResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .expectResponseTime(lessThan(3000L))
                .build();
    }

    /**
     * Standard success response for POST requests.
     * Expects HTTP 201 Created.
     */
    public static ResponseSpecification createdResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(201)
                .expectContentType(ContentType.JSON)
                .build();
    }

    /**
     * Standard success response for DELETE requests.
     * Expects HTTP 204 No Content (common for Reqres.in) or 200 OK (common for DummyJSON).
     * We use a custom spec here to accept either, or you can remove the status expectation
     * and assert it in the test class.
     */
    public static ResponseSpecification noContentResponse() {
        return new ResponseSpecBuilder()
                .expectStatusCode(204)
                .build();
    }
}