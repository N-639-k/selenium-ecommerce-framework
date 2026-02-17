package utils;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

import base.BaseTest;

public class TestListener extends BaseTest implements ITestListener {

    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String path = ScreenshotUtil.capture(driver,
                result.getName()+"_SUCCESS");

        test.pass("Test Passed")
            .addScreenCaptureFromPath(path);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String path = ScreenshotUtil.capture(driver,
                result.getName()+"_FAILED");

        test.fail(result.getThrowable())
            .addScreenCaptureFromPath(path);
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }
}