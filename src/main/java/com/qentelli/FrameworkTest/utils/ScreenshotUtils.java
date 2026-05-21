package com.qentelli.FrameworkTest.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static void captureScreenshot(
            WebDriver driver,
            String folderName,
            String fileName) {

        TakesScreenshot ts =
                (TakesScreenshot) driver;

        File source =
                ts.getScreenshotAs(OutputType.FILE);

        File destination =new File("Screenshots/"+ folderName+ "/"
                + fileName
                + ".png");

        try {

            FileUtils.copyFile(
                    source,
                    destination);

            System.out.println(
                    "Screenshot Saved");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}