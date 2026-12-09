
package com.satish.api.tests;

import com.satish.api.constants.Endpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class LoginApiTests extends BaseApiTest {

    @Test(description = "TC_API_007 - Invalid login returns user not found",
            groups = {"negative"})
    public void TC_API_007_invalidLogin() {

        Response response = api.postForm(
                Endpoints.VERIFY_LOGIN,
                Map.of(
                        "email", "unknown-" + System.nanoTime() + "@example.com",
                        "password", "WrongPass123"
                )
        );

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 404);
        Assert.assertTrue(response.asString().contains("User not found!"));
    }

    @Test(description = "TC_API_008 - Login without email returns 400",
            groups = {"negative"})
    public void TC_API_008_loginWithoutEmail() {

        Response response = api.postForm(
                Endpoints.VERIFY_LOGIN,
                Map.of("password", "WrongPass123")
        );

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
        Assert.assertTrue(response.asString().contains("email or password"));
    }

    @Test(description = "TC_API_009 - DELETE verifyLogin is not supported",
            groups = {"negative"})
    public void TC_API_009_deleteVerifyLoginNotAllowed() {

        Response response = api.deleteForm(
                Endpoints.VERIFY_LOGIN,
                Map.of()
        );

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
        Assert.assertTrue(response.asString().contains("not supported"));
    }
}
