package com.shivamtest.utils;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class WaitUtils {
    private static final Duration TIMEOUT = Duration.ofSeconds(30);

    private WaitUtils() {
    }

    public static WebElement visible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void click(WebDriver driver, By locator) {
        WebElement element = clickable(driver, locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public static void urlEndsWith(WebDriver driver, String suffix) {
        new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.urlContains(suffix));
    }

    public static void urlChanges(WebDriver driver, String previousUrl) {
        new WebDriverWait(driver, TIMEOUT)
                .until(d -> !d.getCurrentUrl().equals(previousUrl));
    }

    public static void urlChangesOrVisible(WebDriver driver, String previousUrl, By locator) {
        new WebDriverWait(driver, TIMEOUT).until(d ->
                !d.getCurrentUrl().equals(previousUrl)
                        || !d.findElements(locator).isEmpty());
    }

    public static void elementCount(WebDriver driver, By locator, int expected) {
        new WebDriverWait(driver, TIMEOUT)
                .until(d -> d.findElements(locator).size() == expected);
    }

    public static void elementGone(WebDriver driver, By locator) {
        new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void selectedValue(WebDriver driver, By locator, String value) {
        new WebDriverWait(driver, TIMEOUT).until(d ->
                new Select(d.findElement(locator))
                        .getFirstSelectedOption()
                        .getAttribute("value")
                        .equals(value));
    }

    public static void textChanges(WebDriver driver, By locator, String previousText) {
        new WebDriverWait(driver, TIMEOUT).until(d ->
                d.findElements(locator).stream()
                        .findFirst()
                        .map(element -> !element.getText().equals(previousText))
                        .orElse(false));
    }

    public static void textEquals(WebDriver driver, By locator, String expectedText) {
        new WebDriverWait(driver, TIMEOUT)
                .until(ExpectedConditions.textToBe(locator, expectedText));
    }
}
