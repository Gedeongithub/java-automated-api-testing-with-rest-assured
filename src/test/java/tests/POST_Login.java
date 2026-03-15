package tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class POST_Login {
    String baseUrl = "https://thinking-tester-contact-list.herokuapp.com";

    @Test
    public void loginTest() {
        Response response =
                given().
                        baseUri(baseUrl).
                        header("Content-Type", "application/json; charset=utf-8").
                        body("""
                                {
                                 "email":"umuringamail.com",
                                 "password":"123450"
                                }
                                """).
                        when().
                        post("/users/login");
        System.out.println(response.prettyPrint());

    }
}
