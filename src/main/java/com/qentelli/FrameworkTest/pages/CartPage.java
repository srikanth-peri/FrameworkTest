package com.qentelli.FrameworkTest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartItems = By.className("cart_item");

    By removeBtn =
            By.id("remove-sauce-labs-backpack");

    public int getCartSize() {

        return driver.findElements(cartItems).size();
    }

    public void removeProduct() {

        driver.findElement(removeBtn).click();
    }
}