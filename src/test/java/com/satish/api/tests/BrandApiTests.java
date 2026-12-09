
package com.satish.api.tests;

import com.satish.api.constants.Endpoints;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrandApiTests extends BaseApiTest {

    @Test(description = "TC_API_005 - Get all brands",
            groups = {"smoke", "regression"})
    public void TC_API_005_getAllBrands() {

        Response response = api.get(Endpoints.BRANDS);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
        Assert.assertTrue(response.asString().contains("brands"));
    }

    @Test(description = "TC_API_006 - PUT brands list is not supported",
            groups = {"negative"})
    public void TC_API_006_putBrandsListNotAllowed() {

        Response response = api.putForm(Endpoints.BRANDS,
                java.util.Map.of());

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
        Assert.assertTrue(response.asString().contains("not supported"));
    }
}
