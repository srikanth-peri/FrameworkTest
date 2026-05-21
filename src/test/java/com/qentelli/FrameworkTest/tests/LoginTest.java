package com.qentelli.FrameworkTest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FrameworkTest.base.BaseTest;
import com.qentelli.FrameworkTest.pages.LoginPage;
import com.qentelli.FrameworkTest.pages.ProductsPage;
import com.qentelli.FrameworkTest.utils.ExcelReader;
import com.qentelli.FrameworkTest.utils.ScreenshotUtils;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        String filePath =
        "src/main/resources/testdata/testdata.xlsx";

        String username =
        ExcelReader.getCellData(
                filePath,
                "LoginData",
                1,
                0);

        String password =
        ExcelReader.getCellData(
                filePath,
                "LoginData",
                1,
                1);

        System.out.println(
                "Username : "
                + username);

        System.out.println(
                "Password : "
                + password);

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                username,
                password);

        ProductsPage productsPage =
                new ProductsPage(driver);

        System.out.println(
                "Actual Title : "
                + productsPage.getPageTitle());

        try {

            Assert.assertEquals(
                    productsPage.getPageTitle(),
                    "Products");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "success",
                    "LoginSuccess");

        } catch (AssertionError e) {

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "failure",
                    "LoginFailure");

            throw e;
        }
    }
}