package com.qentelli.FrameworkTest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FrameworkTest.base.BaseTest;
import com.qentelli.FrameworkTest.pages.LoginPage;
import com.qentelli.FrameworkTest.pages.ProductsPage;
import com.qentelli.FrameworkTest.utils.ExcelReader;
import com.qentelli.FrameworkTest.utils.ScreenshotUtils;

public class ProductTest extends BaseTest {

    @Test
    public void addProductsTest() {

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

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                username,
                password);

        ProductsPage productsPage =
                new ProductsPage(driver);

        try {

            Assert.assertEquals(
                    productsPage.getPageTitle(),
                    "Products");

            productsPage.addProducts();

            System.out.println(
                    "Products added to cart successfully");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "success",
                    "ProductsAdded");

        } catch (AssertionError e) {

            System.out.println(
                    "Failed to add products to cart");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "failure",
                    "ProductsFailed");

            throw e;
        }
    }
}