package com.qentelli.FrameworkTest.listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import com.qentelli.FrameworkTest.utils.ExtentManager;

public class TestListener
implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReport();

    ExtentTest test;

    @Override
    public void onTestStart(
            ITestResult result) {

        test =
        extent.createTest(
        result.getName());
    }

    @Override
    public void onTestSuccess(
            ITestResult result) {

        WebDriver driver =
        (WebDriver) result.getTestContext()
        .getAttribute("driver");

        captureScreenshot(
                driver,
                result.getName());

        test.pass("Test Passed");

        try {

            test.addScreenCaptureFromPath(
                    "./screenshots/"
                    + result.getName()
                    + ".png");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestFailure(
            ITestResult result) {

        WebDriver driver =
        (WebDriver) result.getTestContext()
        .getAttribute("driver");

        captureScreenshot(
                driver,
                result.getName());

        test.fail(result.getThrowable());

        try {

            test.addScreenCaptureFromPath(
                    "./screenshots/"
                    + result.getName()
                    + ".png");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(
            ITestContext context) {

        extent.flush();
    }

    public void captureScreenshot(
            WebDriver driver,
            String testName) {

        TakesScreenshot ts =
                (TakesScreenshot) driver;

        File source =
                ts.getScreenshotAs(
                OutputType.FILE);

        File destination =
                new File(
                "test-output/screenshots/"
                + testName
                + ".png");

        try {

            destination
            .getParentFile()
            .mkdirs();

            FileUtils.copyFile(
                    source,
                    destination);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}