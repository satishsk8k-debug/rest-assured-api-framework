package com.satish.api.listeners;

import org.testng.*;

public class ApiTestListener implements ITestListener, ISuiteListener {
    @Override public void onStart(ISuite suite) { Reporter.log("API suite started: " + suite.getName(), true); }
    @Override public void onTestStart(ITestResult result) { Reporter.log("START: " + result.getName(), true); }
    @Override public void onTestSuccess(ITestResult result) { Reporter.log("PASS: " + result.getName(), true); }
    @Override public void onTestFailure(ITestResult result) {
        Reporter.log("FAIL: " + result.getName() + " => " + result.getThrowable(), true);
    }
    @Override public void onFinish(ISuite suite) { Reporter.log("API suite finished: " + suite.getName(), true); }
}
