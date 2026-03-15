package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloads.ContactPayload;
import utils.AuthUtil;
import utils.RegisteredUserUtil;

import static io.restassured.RestAssured.given;

public class AddContactTest {
    private RegisteredUserUtil registeredUser;

    @BeforeClass
    public void setup(){
        registeredUser = AuthUtil.registerUser();
        AuthUtil.loginUser(registeredUser);
    }

    @Test
    public void addContactTest(){
        ContactPayload contactPayload = new ContactPayload();
        contactPayload.setFirstName("Umuringa1");
        contactPayload.setLastName("Miller");
        contactPayload.setBirthdate("2000-02-02");
        contactPayload.setEmail("umuringa4@gmail.com");
        contactPayload.setPhone("0792324453");
        contactPayload.setStreet1("KG123");
        contactPayload.setStreet2("Apt. 5");
        contactPayload.setCity("Kigali");
        contactPayload.setStateProvince("Kigali");
        contactPayload.setPostalCode("A1A1A1");
        contactPayload.setCountry("Rwanda");

        given()
                .baseUri("https://thinking-tester-contact-list.herokuapp.com")
                .header("Authorization", registeredUser.getToken())
                .contentType("application/json")
                .body(contactPayload)
                .when()
                .post("/contacts")
                .then()
                .statusCode(201)
                .log().all();
        System.out.println("Contact is added");
    }
}
