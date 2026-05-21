package com.qentelli.FrameworkTest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qentelli.FrameworkTest.base.BaseTest;
import com.qentelli.FrameworkTest.pages.CartPage;
import com.qentelli.FrameworkTest.pages.LoginPage;
import com.qentelli.FrameworkTest.pages.ProductsPage;
import com.qentelli.FrameworkTest.utils.ExcelReader;
import com.qentelli.FrameworkTest.utils.ScreenshotUtils;

public class CartTest extends BaseTest {

    @Test
    public void removeProductTest() {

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

        productsPage.addProducts();

        System.out.println(
                "Products added to cart successfully");

        productsPage.clickCart();

        CartPage cartPage =
                new CartPage(driver);

        try {

            Assert.assertEquals(
                    cartPage.getCartSize(),
                    2);

            cartPage.removeProduct();

            System.out.println(
                    "Product removed from cart successfully");

            Assert.assertEquals(
                    cartPage.getCartSize(),
                    1);

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "success",
                    "ProductRemoved");

        } catch (AssertionError e) {

            System.out.println(
                    "Failed to remove product from cart");

            ScreenshotUtils.captureScreenshot(
                    driver,
                    "failure",
                    "CartFailed");

            throw e;
        }
    }
}