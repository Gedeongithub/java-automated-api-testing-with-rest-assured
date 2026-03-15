package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class POST_Register {
    String baseUrl ="https://thinking-tester-contact-list.herokuapp.com/contacts/";
    @Test
    public void registerContact(){
        given().
        baseUri(baseUrl).
        header("Content-Type","application/json; charset=utf-8").
        body("""
                {
                "firstName":"Umuringa",
                "lastName":"Rach",
                "email":"umuring@gmail.com",
                "password":"1234567890"
                }
                """).
                when().
                post("/addUser").
                then().
                log().all()
                .statusCode(201);

    }
}
