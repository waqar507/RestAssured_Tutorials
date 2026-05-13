import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    public static void main(String[] args) {
        // The base URL for the API
        baseURI = "https://jsonplaceholder.typicode.com";
//        callApiWithDataWithPathParam(1);
//        System.out.println("---------------------------------------------------");
//        callApiWithDataWithPathParam(10);

        callApiWithDataWithQueryParam();
    }

    public static void callApiWithDataWithPathParam(int recordNumber) {
        given()
                .auth()
                .preemptive().basic("", "")
                .header("Content-Type", "application/json")
                .when()
                .get("/posts/" + recordNumber)
                .then()
                .statusCode(200) // Asserts that status is 200 OK
//                .body("id", equalTo(1)) // Asserts 'id' field is 1
//                .body("title", notNullValue()) // Asserts 'title' is not empty
                .log().all(); // Logs the entire response to console

    }

    public static void callApiWithDataWithQueryParam() {

        String jsonBody = "{\n" +
                "        \"userId\": 10,\n" +
                "        \"id\": 100,\n" +
                "        \"title\": \"at nam consequatur ea labore ea harum\",\n" +
                "        \"body\": \"shank\"\n" +
                "    }";
        given()
                //.queryParam("userId", "1")
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .when()
                .post("/posts/")

                .then()
                .statusCode(201) // Asserts that status is 200 OK
                .statusLine("HTTP/1.1 201 Created")

//                .body("id", equalTo(1)) // Asserts 'id' field is 1
//                .body("title", notNullValue()) // Asserts 'title' is not empty
                .log().all(); // Logs the entire response to console

    }
}