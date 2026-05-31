package com.api.tests;

import com.api.base.AuthService;
import com.api.model.request.LoginRequest;
import com.api.model.response.LoginResponse;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoginAPITests {

    @Test
    public void loginTests(){
        baseURI = "http://64.227.160.186:8080/api/auth/";

        AuthService authService = new AuthService();
        LoginRequest loginRequest = new LoginRequest("uday1234","uday12345");


        Response response = /*given()
                //.baseUri("http://64.227.160.186:8080/api/auth/")
                .header("Content-type","application/json")
                .body("{\"username\": \"uday1234\", \"password\": \"uday12345\"}")
                .when()
                .log().all()
                .post("/login");*/

                //authService.login("{\"username\": \"uday1234\", \"password\": \"uday12345\"}");

                authService.login(loginRequest);

                response.then()
                .log().all()
                .statusCode(200)
                .time(lessThan(3000L));


                LoginResponse loginResponse = response.as(LoginResponse.class);
        System.out.println("=============RESPONSE================");
                System.out.println(response.asPrettyString());
        System.out.println("=============TOKEN Value================");
        System.out.println(loginResponse.getToken());
        System.out.println(loginResponse.getEmail());
        System.out.println(loginResponse.getId());

        Assert.assertEquals(response.getStatusCode(),200);
        Assert.assertTrue(loginResponse.getToken()!=null);
        Assert.assertNotNull(loginResponse.getToken());
        Assert.assertEquals(loginResponse.getEmail(),"rahul.sharma03@gmail.com");



    }
}
