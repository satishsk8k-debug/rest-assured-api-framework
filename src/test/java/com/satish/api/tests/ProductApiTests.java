
package com.satish.api.tests;

import com.satish.api.constants.Endpoints;
import com.satish.api.data.SearchData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class ProductApiTests extends BaseApiTest {

    @Test(description = "TC_API_001 - Get all products",
            groups = {"smoke", "regression"})
    public void TC_API_001_getAllProducts() {

        Response response = api.get(Endpoints.PRODUCTS);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
        Assert.assertTrue(response.asString().contains("products"));
    }

    @Test(description = "TC_API_002 - POST products list is not supported",
            groups = {"negative"})
    public void TC_API_002_postProductsListNotAllowed() {

        Response response = api.postFormWithoutParams(Endpoints.PRODUCTS);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 405);
        Assert.assertTrue(response.asString().contains("not supported"));
    }

    @Test(description = "TC_API_003 - Search products using DataProvider",
            dataProvider = "productSearchTerms",
            dataProviderClass = SearchData.class,
            groups = {"smoke", "regression"})
    public void TC_API_003_searchProducts(String term) {

        Response response = api.postForm(
                Endpoints.SEARCH,
                Map.of("search_product", term)
        );

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 200);
        Assert.assertTrue(response.asString().contains("products"));
    }

    @Test(description = "TC_API_004 - Search without required parameter",
            groups = {"negative"})
    public void TC_API_004_searchWithoutParameter() {

        Response response = api.postFormWithoutParams(Endpoints.SEARCH);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("responseCode"), 400);
        Assert.assertTrue(response.asString().contains("search_product"));
    }
}
