package com.srm.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.srm.utils.ExtentManager;
import com.srm.utils.ScreenshotUtil;
import com.srm.base.BaseTest;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getReport();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("✅ Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("❌ Test Failed");
        test.fail(result.getThrowable()); // shows actual error

        try {
            Object currentClass = result.getInstance();
            WebDriver driver = ((BaseTest) currentClass).driver;

            String path = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }
    } 

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped");
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite Started");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("Test Suite Finished");
    }
}