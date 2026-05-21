package com.qentelli.FrameworkTest.utils;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReport() {

        if(extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                    "test-output/ExtentReport.html");

            reporter.config()
                    .setReportName(
                    "Automation Report");

            reporter.config()
                    .setDocumentTitle(
                    "Framework Report");

            extent =
                    new ExtentReports();

            extent.attachReporter(
                    reporter);
        }

        return extent;
    }
}