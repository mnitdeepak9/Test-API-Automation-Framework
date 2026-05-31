package com.api.tests;

import com.api.base.AuthService;
import com.api.model.request.SignUpRequest;
import com.beust.ah.A;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.lessThan;

public class AccountCreationTest {

    @Test
    public void createAccountTest(){
        AuthService authService = new AuthService();
        SignUpRequest signUpRequest = new SignUpRequest.Builder()
                .userName("disha123")
                .password("disha123")
                .firstname("Disha")
                .lastname("Bhatt")
                .email("isha@yahoo.com")
                .mobileNumber("1234567")
                .build();

        Response response = authService.signUp(signUpRequest);

        response.then()
                .log().all()
                .statusCode(500)
                .time(lessThan(3000L));

        System.out.println("=============RESPONSE================");
        System.out.println(response.asPrettyString());


    }
}
