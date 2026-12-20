package com.shivamtest.listeners;

import com.shivamtest.tests.BaseTest;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        if (!(result.getInstance() instanceof BaseTest baseTest)) {
            return;
        }

        WebDriver driver = BaseTest.getDriver();
        if (driver == null) {
            return;
        }

        File screenshotDirectory = new File("reports/screenshots");
        if (!screenshotDirectory.exists() && !screenshotDirectory.mkdirs()) {
            throw new IllegalStateException("Could not create screenshot directory");
        }

        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destination = new File(screenshotDirectory, result.getName() + ".png");

        try {
            FileUtils.copyFile(source, destination);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save failure screenshot", e);
        }
    }
}
