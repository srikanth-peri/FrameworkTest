package com.qentelli.FrameworkTest.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod
    public void setup(
            ITestContext context) {

        ChromeOptions options =
                new ChromeOptions();

        options.addArguments(
                "--disable-notifications");

        options.addArguments(
                "--incognito");

        driver =
                new ChromeDriver(options);

        context.setAttribute(
                "driver",
                driver);

        driver.manage()
                .window()
                .maximize();

        driver.manage()
                .timeouts()
                .implicitlyWait(
                Duration.ofSeconds(10));

        driver.get(
        "https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();
        }
    }
}