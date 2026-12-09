package com.satish.base;

import okhttp3.mockwebserver.MockWebServer;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class ApiTestBase {
    protected static MockWebServer server;
    protected String baseUrl;

    @BeforeClass
    public void startMockApi() throws Exception {
        server = new MockWebServer();
        server.start();
        baseUrl = server.url("/").toString();
    }

    @AfterClass(alwaysRun = true)
    public void stopMockApi() throws Exception {
        if (server != null) server.shutdown();
    }
}
