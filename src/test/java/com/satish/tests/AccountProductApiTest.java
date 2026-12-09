package com.satish.tests;

import com.satish.base.ApiTestBase;
import okhttp3.mockwebserver.MockResponse;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AccountProductApiTest extends ApiTestBase {

    @Test
    public void signupShouldCreateAccount() {
        server.enqueue(new MockResponse().setResponseCode(201)
                .addHeader("Content-Type", "application/json")
                .setBody("{\\"id\\":101,\\"message\\":\\"Account created\\"}"));

        given().baseUri(baseUrl).contentType("application/json")
                .body("{\\"name\\":\\"Satish Demo\\",\\"email\\":\\"satish@example.test\\",\\"password\\":\\"Pass@123\\"}")
        .when().post("/api/signup")
        .then().statusCode(201).body("id", equalTo(101))
                .body("message", equalTo("Account created"));
    }

    @Test
    public void loginShouldReturnAccessToken() {
        server.enqueue(new MockResponse().setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody("{\\"accessToken\\":\\"demo-token-123\\",\\"user\\":{\\"email\\":\\"satish@example.test\\"}}"));

        given().baseUri(baseUrl).contentType("application/json")
                .body("{\\"email\\":\\"satish@example.test\\",\\"password\\":\\"Pass@123\\"}")
        .when().post("/api/login")
        .then().statusCode(200).body("accessToken", not(emptyString()))
                .body("user.email", equalTo("satish@example.test"));
    }

    @Test
    public void productSearchShouldReturnMatchingProduct() {
        server.enqueue(new MockResponse().setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody("{\\"items\\":[{\\"id\\":7,\\"name\\":\\"Running Shoes\\"}],\\"total\\":1}"));

        given().baseUri(baseUrl).queryParam("q", "shoes")
        .when().get("/api/products/search")
        .then().statusCode(200).body("total", equalTo(1))
                .body("items[0].name", containsString("Shoes"));
    }

    @Test
    public void logoutShouldInvalidateSession() {
        server.enqueue(new MockResponse().setResponseCode(200)
                .addHeader("Content-Type", "application/json")
                .setBody("{\\"message\\":\\"Logged out\\"}"));

        given().baseUri(baseUrl).header("Authorization", "Bearer demo-token-123")
        .when().post("/api/logout")
        .then().statusCode(200).body("message", equalTo("Logged out"));
    }
}
