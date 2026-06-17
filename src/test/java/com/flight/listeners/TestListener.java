package com.flight.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.flight.utilities.ScreenshotUtils;
import com.flight.base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test Failed : "
                + result.getName());

        try {

            ScreenshotUtils.captureScreenshot(
                    BaseTest.driver,
                    result.getName());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}