package com.shivamtest.pages;

import com.shivamtest.utils.WaitUtils;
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
    private static final By INVENTORY_ITEM = By.className("inventory_item");

    private final WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCustomerInformation(String firstName, String lastName, String postalCode) {
        WaitUtils.visible(driver, FIRST_NAME).clear();
        driver.findElement(FIRST_NAME).sendKeys(firstName);
        WaitUtils.visible(driver, LAST_NAME).clear();
        driver.findElement(LAST_NAME).sendKeys(lastName);
        WaitUtils.visible(driver, POSTAL_CODE).clear();
        driver.findElement(POSTAL_CODE).sendKeys(postalCode);
    }

    public void continueCheckout() {
        String previousUrl = driver.getCurrentUrl();
        WaitUtils.click(driver, CONTINUE);
        WaitUtils.urlChangesOrVisible(driver, previousUrl, ERROR);
    }

    public String getErrorMessage() {
        return WaitUtils.visible(driver, ERROR).getText();
    }

    public List<String> getItemNames() {
        WaitUtils.visible(driver, ITEM_NAMES);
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
        WaitUtils.click(driver, FINISH);
        WaitUtils.visible(driver, COMPLETE_HEADER);
    }

    public String getCompletionMessage() {
        return WaitUtils.visible(driver, COMPLETE_HEADER).getText();
    }

    public void cancel() {
        String previousUrl = driver.getCurrentUrl();
        WaitUtils.click(driver, CANCEL);
        WaitUtils.urlChanges(driver, previousUrl);
    }

    public void backHome() {
        WaitUtils.click(driver, BACK_HOME);
        WaitUtils.urlEndsWith(driver, "/inventory.html");
        WaitUtils.visible(driver, INVENTORY_ITEM);
    }

    private double amount(By locator) {
        String text = WaitUtils.visible(driver, locator).getText();
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }
}
