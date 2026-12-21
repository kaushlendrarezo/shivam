package com.shivamtest.pages;

import com.shivamtest.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    private static final By NAME = By.className("inventory_details_name");
    private static final By PRICE = By.className("inventory_details_price");
    private static final By BACK_BUTTON = By.id("back-to-products");

    private final WebDriver driver;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getName() {
        return WaitUtils.visible(driver, NAME).getText();
    }

    public String getPrice() {
        return WaitUtils.visible(driver, PRICE).getText();
    }

    public void backToProducts() {
        WaitUtils.click(driver, BACK_BUTTON);
        WaitUtils.visible(driver, By.className("title"));
    }
}
