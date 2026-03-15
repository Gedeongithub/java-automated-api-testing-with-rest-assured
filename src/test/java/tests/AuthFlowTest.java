package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AuthFlowTest {
    String token;

    String baseUrl = "https://thinking-tester-contact-list.herokuapp.com";
    @Test
    public void register(){
        String email = "elyse1@gmail.com";

        token = given().
        baseUri(baseUrl).
        contentType("application/json").
        body("""
                {"firstName":"elyse",
                 "lastName":"Test",
                 "email":"%s",
                 "password":"12345678"}
                """.formatted(email)).
                when().
                post("/users").
                then().log().body().
                statusCode(201).toString();

    }
}
