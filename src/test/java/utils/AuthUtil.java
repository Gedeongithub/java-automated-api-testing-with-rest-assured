package utils;

import io.restassured.path.json.JsonPath;
import payloads.LoginPayload;
import payloads.UserPayload;
import static io.restassured.RestAssured.given;

public class AuthUtil {
    private static final String baseUrl ="https://thinking-tester-contact-list.herokuapp.com";
    public static RegisteredUserUtil registeredUserUtil;

    //Let's register a use and store credentials
    public static RegisteredUserUtil registerUser(){
        registeredUserUtil = new RegisteredUserUtil();

    //letts generate unique email
        String email = "elyse"+System.currentTimeMillis()+"@gmail.com";
        String password = "1234567890";

    // prepare payload
        UserPayload payload = new UserPayload();
        payload.setFirstName("elyse");
        payload.setLastName("Muhorateta");
        payload.setEmail(email);
        payload.setPassword(password);

    //call registration endpont
    String response =given()
                    .baseUri(baseUrl)
                    .contentType("application/json")
                    .body(payload)
                .when()
                    .post("/users")
                .then()
                    .statusCode(201)
                    .log().all()
                    .extract().asString();
    //Parse response to get user id

        JsonPath json = new JsonPath(response);
        String userId = json.getString("user._id");
        String token = json.getString("token");

    //Store in RegisteredUserUtil
        registeredUserUtil.setEmail(email);
        registeredUserUtil.setPassword(password);
        registeredUserUtil.setId(userId);
        registeredUserUtil.setToken(token);
        System.out.println("-------------------------------");
        System.out.println("Registered User Email: " + email);
        System.out.println("Registered User ID: " + userId);

        return registeredUserUtil;
    }

    //Login after being registered
    public static void loginUser(RegisteredUserUtil user){
        LoginPayload payload = new LoginPayload();
        payload.setEmail(user.getEmail());
        payload.setPassword(user.getPassword());

        String response =
                given()
                        .baseUri(baseUrl)
                        .contentType("application/json")
                        .body(payload)
                        .when()
                        .post("/users/login")
                        .then()
                        .statusCode(200)
                        .extract()
                        .asString();
        JsonPath json = new JsonPath(response);
        System.out.println("Logged in user: "+json.prettify());
        String token = json.getString("token");
        user.setToken(token);
    }
}
