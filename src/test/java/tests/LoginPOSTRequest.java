package tests;

import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloads.LoginPayload;
import utils.AuthUtil;
import utils.RegisteredUserUtil;

import static io.restassured.RestAssured.given;

public class LoginPOSTRequest {
    private RegisteredUserUtil registeredUser;
    private LoginPayload loggedInUser;

    @BeforeClass
    public void setup(){
        registeredUser = AuthUtil.registerUser();
        loggedInUser = new LoginPayload();
        loggedInUser.setEmail(registeredUser.getEmail());
        loggedInUser.setPassword(registeredUser.getPassword());
    }

    @Test
    public void LoginUser(){
        System.out.println("Logged in");
        AuthUtil.loginUser(registeredUser);

    }
}
