package com.shivamtest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private static final By ITEM_NAMES = By.cssSelector(".cart_item .inventory_item_name");
    private static final By CART_ITEMS = By.className("cart_item");
    private static final By CHECKOUT = By.id("checkout");
    private static final By CONTINUE_SHOPPING = By.id("continue-shopping");

    private final WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getItemNames() {
        return driver.findElements(ITEM_NAMES).stream().map(element -> element.getText()).toList();
    }

    public int getItemCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    public String getItemQuantity(String productName) {
        String xpath = "//div[contains(@class,'cart_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]//div[@class='cart_quantity']";
        return driver.findElement(By.xpath(xpath)).getText();
    }

    public void removeProduct(String productName) {
        String xpath = "//div[contains(@class,'cart_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]//button";
        driver.findElement(By.xpath(xpath)).click();
    }

    public void checkout() {
        driver.findElement(CHECKOUT).click();
    }

    public void continueShopping() {
        driver.findElement(CONTINUE_SHOPPING).click();
    }
}
