package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class Demo1_GET_Request {
    String baseUrl = "https://thinking-tester-contact-list.herokuapp.com/contacts/69ada2243019140015b78aa7";
    String token ="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OWFkOGFiNzEzNjFmZDAwMTVjZmI2ZjUiLCJpYXQiOjE3NzMxMzk2MTV9.5bXXAWSmGkkPQFOayUQ3rqwY3Xc6iO7LT7_6fwqPBpw";
    @Test
    public void getWeatherDetails(){
        given()
                .header("Authorization",token)
        .when()
        .get(baseUrl)
        .then()
        .statusCode(200)
                .log().body()
        .statusLine("HTTP/1.1 200 OK")
        .assertThat().body("firstName",equalTo("Gedeon"))
        .header("Content-Type","application/json; charset=utf-8" );
    }
}
