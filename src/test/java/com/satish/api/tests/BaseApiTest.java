package com.satish.api.tests;

import com.satish.api.client.ApiClient;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
import org.testng.Reporter;

public abstract class BaseApiTest {

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() { Reporter.log("===== REST Assured API suite starting =====", true); }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() { Reporter.log("===== REST Assured API suite finished =====", true); }
    protected ApiClient api;

    @BeforeClass(alwaysRun = true)
    public void createApiClient() {
        api = new ApiClient();
    }
}
