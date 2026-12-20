package com.shivamtest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE = By.id("continue");
    private static final By CANCEL = By.id("cancel");
    private static final By FINISH = By.id("finish");
    private static final By ERROR = By.cssSelector("[data-test='error']");
    private static final By ITEM_NAMES = By.cssSelector(".cart_item .inventory_item_name");
    private static final By SUBTOTAL = By.className("summary_subtotal_label");
    private static final By TAX = By.className("summary_tax_label");
    private static final By TOTAL = By.className("summary_total_label");
    private static final By COMPLETE_HEADER = By.className("complete-header");
    private static final By BACK_HOME = By.id("back-to-products");

    private final WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCustomerInformation(String firstName, String lastName, String postalCode) {
        driver.findElement(FIRST_NAME).clear();
        driver.findElement(FIRST_NAME).sendKeys(firstName);
        driver.findElement(LAST_NAME).clear();
        driver.findElement(LAST_NAME).sendKeys(lastName);
        driver.findElement(POSTAL_CODE).clear();
        driver.findElement(POSTAL_CODE).sendKeys(postalCode);
    }

    public void continueCheckout() {
        driver.findElement(CONTINUE).click();
    }

    public String getErrorMessage() {
        return driver.findElement(ERROR).getText();
    }

    public List<String> getItemNames() {
        return driver.findElements(ITEM_NAMES).stream().map(element -> element.getText()).toList();
    }

    public double getSubtotal() {
        return amount(SUBTOTAL);
    }

    public double getTax() {
        return amount(TAX);
    }

    public double getTotal() {
        return amount(TOTAL);
    }

    public void finishOrder() {
        driver.findElement(FINISH).click();
    }

    public String getCompletionMessage() {
        return driver.findElement(COMPLETE_HEADER).getText();
    }

    public void cancel() {
        driver.findElement(CANCEL).click();
    }

    public void backHome() {
        driver.findElement(BACK_HOME).click();
    }

    private double amount(By locator) {
        String text = driver.findElement(locator).getText();
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }
}
