package com.satish.api.data;

import org.testng.annotations.DataProvider;

public class SearchData {
    @DataProvider(name = "productSearchTerms")
    public static Object[][] productSearchTerms() {
        return new Object[][] {{"top"}, {"tshirt"}, {"jean"}};
    }
}
