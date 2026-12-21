package com.shivamtest.pages;

import com.shivamtest.utils.WaitUtils;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private static final By ITEM_NAMES = By.cssSelector(".cart_item .inventory_item_name");
    private static final By CART_ITEMS = By.className("cart_item");
    private static final By CHECKOUT = By.id("checkout");
    private static final By CONTINUE_SHOPPING = By.id("continue-shopping");
    private static final By FIRST_NAME = By.id("first-name");
    private static final By INVENTORY_ITEM = By.className("inventory_item");

    private final WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getItemNames() {
        WaitUtils.visible(driver, ITEM_NAMES);
        return driver.findElements(ITEM_NAMES).stream().map(element -> element.getText()).toList();
    }

    public int getItemCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    public String getItemQuantity(String productName) {
        String xpath = "//div[contains(@class,'cart_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]//div[@class='cart_quantity']";
        return WaitUtils.visible(driver, By.xpath(xpath)).getText();
    }

    public void removeProduct(String productName) {
        int before = getItemCount();
        String xpath = "//div[contains(@class,'cart_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]//button";
        WaitUtils.click(driver, By.xpath(xpath));
        WaitUtils.elementCount(driver, CART_ITEMS, before - 1);
    }

    public void checkout() {
        WaitUtils.click(driver, CHECKOUT);
        WaitUtils.urlEndsWith(driver, "/checkout-step-one.html");
        WaitUtils.visible(driver, FIRST_NAME);
    }

    public void continueShopping() {
        WaitUtils.click(driver, CONTINUE_SHOPPING);
        WaitUtils.urlEndsWith(driver, "/inventory.html");
        WaitUtils.visible(driver, INVENTORY_ITEM);
    }
}
