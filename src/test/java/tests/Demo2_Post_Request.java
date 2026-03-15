package tests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.RestUtils;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class Demo2_Post_Request {
    public static HashMap map = new HashMap();


    @BeforeClass
    public void postdata(){
        map.put("firstName", RestUtils.getFirstName());
        map.put("lastName",RestUtils.getLastName());
//        map.put("username",RestUtils.getUserName());
        map.put("password",RestUtils.getPasswordName());
        map.put("email",RestUtils.getEmail());

        RestAssured.baseURI ="https://thinking-tester-contact-list.herokuapp.com/contacts";
        RestAssured.basePath="/addUser";
    }
    @Test
    public void testPost(){
        given().
        contentType("application/json; charset=utf-8").
                body(map).
        when().
                post()
                .then().statusCode(201)
                .and()
                .body("SuccessCode",equalTo("OPERATION_SUCCESS"))
                .and()
                .body("Message",equalTo("Operation completed successfully"));
    }
}

