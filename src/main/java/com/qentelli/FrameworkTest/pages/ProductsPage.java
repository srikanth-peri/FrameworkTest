

package com.qentelli.FrameworkTest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    By title = By.className("title");

    By backpack =
            By.id("add-to-cart-sauce-labs-backpack");

    By bikeLight =
            By.id("add-to-cart-sauce-labs-bike-light");

    By cartButton =
            By.className("shopping_cart_link");

    public String getPageTitle() {
        return driver.findElement(title).getText();
    }

    public void addProducts() {

        driver.findElement(backpack).click();
        driver.findElement(bikeLight).click();
    }

    public void clickCart() {
        driver.findElement(cartButton).click();
    }
}