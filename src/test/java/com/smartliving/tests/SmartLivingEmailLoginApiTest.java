package com.smartliving.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SmartLivingEmailLoginApiTest {

    @Test
    public void testEmailLoginApi() {
        String email = System.getProperty("test.email", "user@example.com");
        String password = System.getProperty("test.password", "dummyPassword");
        String payload = String.format("""
                {
                    "identity": "%s",
                    "secret": "%s",
                    "externalLogin": true
                }
                """, email, password);

        Response response = given()
                .baseUri("https://smartliving.jio.com")
                .contentType(ContentType.JSON)
                .header("accept", "application/json, text/plain, */*")
                .header("logintype", "EMAIL")
                .header("origin", "https://smartliving.jio.com")
                .header("referer", "https://smartliving.jio.com/login")
                .header("sec-fetch-dest", "empty")
                .header("sec-fetch-mode", "cors")
                .header("sec-fetch-site", "same-origin")
                .header("user-agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/151.0.0.0 Safari/537.36")
                .body(payload)
                .when()
                .post("/auth/login")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();

        String sessionId = response.getHeader("sessionid");
        Assert.assertNotNull(sessionId, "Expected sessionid header in login response");
        System.out.println("Login API passed! sessionid received: " + sessionId);
    }
}