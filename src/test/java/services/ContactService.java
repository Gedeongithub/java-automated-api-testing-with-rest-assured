package services;

import payloads.ContactPayload;

import static io.restassured.RestAssured.given;

public class ContactService {
    static String baseUrl ="https://thinking-tester-contact-list.herokuapp.com";
    public static String createContact(String token, ContactPayload contactPayload){
        return given()
                    .baseUri(baseUrl)
                    .header("Authorization",token)
                    .contentType("application/json")
                    .body(contactPayload)
                .when()
                    .post("/contacts")
                .then()
                    .statusCode(201)
                    .log().all()
                    .extract()
                    .path("_id");

    }

}
