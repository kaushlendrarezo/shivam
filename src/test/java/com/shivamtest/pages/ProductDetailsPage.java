package com.shivamtest.pages;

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
        return driver.findElement(NAME).getText();
    }

    public String getPrice() {
        return driver.findElement(PRICE).getText();
    }

    public void backToProducts() {
        driver.findElement(BACK_BUTTON).click();
    }
}
