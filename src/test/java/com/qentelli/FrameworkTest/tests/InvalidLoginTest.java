package com.qentelli.FrameworkTest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FrameworkTest.base.BaseTest;
import com.qentelli.FrameworkTest.pages.LoginPage;
import com.qentelli.FrameworkTest.utils.ExcelReader;
import com.qentelli.FrameworkTest.utils.ScreenshotUtils;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLoginTest() {

        String filePath =
        "src/main/resources/testdata/testdata.xlsx";

        String username =
        ExcelReader.getCellData(
                filePath,
                "LoginData",
                2,
                0);

        String password =
        ExcelReader.getCellData(
                filePath,
                "LoginData",
                2,
                1);

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                username,
                password);

        String currentUrl =
                driver.getCurrentUrl();

        try {

            Assert.assertFalse(
                    currentUrl.contains(
                    "inventory"));

            System.out.println(
                    "Invalid login validation successful");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "success",
                    "InvalidLoginSuccess");

        } catch (AssertionError e) {

            System.out.println(
                    "Invalid login validation failed");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "failure",
                    "InvalidLoginFailure");

            throw e;
        }
    }
}