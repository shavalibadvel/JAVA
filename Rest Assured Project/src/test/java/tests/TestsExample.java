//package tests;
//
//import static io.restassured.RestAssured.*;
//
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//import org.json.simple.JSONObject;
//import org.testng.Assert;
//import org.testng.annotations.Test;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import static io.restassured.matcher.RestAssuredMatchers.*;
//import static org.hamcrest.Matchers.*;
//
//public class TestsExample {
//    @Test
//    void test_1() {
//        String url = "https://reqres.in/api/users?page=2";
//        Response response=get("https://reqres.in/api/users?page=2");
//        System.out.println(response.getStatusCode());
//        System.out.println(response.getTime());
//        System.out.println(response.getBody().asString());
//        int statusCode=response.getStatusCode();
//        Assert.assertEquals(statusCode,200);
//    }
//    @Test
//    void test_2() {
//        given().get("https://reqres.in/api/users?page=2").
//                then().statusCode(200).
//                        body("data[0].email",equalTo("michael.lawson@reqres.in"));
//        given().get("https://reqres.in/api/users?page=2").
//                then().statusCode(200).
//                body("data[0].id",equalTo(7)).log().body();
//    }
//    @Test
//    void test_3() {
//        baseURI="https://reqres.in/api/users?page=2";
//        given().get().
//        then().
//                body("data.first_name",hasItem("Janet"));
//
//    }
//    @Test
//    void postTest_1() {
//        baseURI="https://reqres.in/api";
////        Map<String,String> map=new HashMap<>();
////        map.put(  "name", "morpheus");
////        map.put("job", "leader");
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put( "name", "morpheus");
//        jsonObject.put("job", "leader");
//        //System.out.println(jsonObject);
//        given().
//                header("Content-Type","application/json").
//                contentType(ContentType.JSON).
//                accept(ContentType.JSON).
//                body(jsonObject.toJSONString()).
//                when().post("/users").then().log().body();
//    }
//}
