package com.shivamtest.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage {
    private static final By TITLE = By.className("title");
    private static final By ITEMS = By.className("inventory_item");
    private static final By ITEM_NAMES = By.className("inventory_item_name");
    private static final By CART_BADGE = By.className("shopping_cart_badge");
    private static final By CART_LINK = By.className("shopping_cart_link");
    private static final By SORT = By.className("product_sort_container");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By MENU_CLOSE = By.id("react-burger-cross-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");
    private static final By RESET_LINK = By.id("reset_sidebar_link");

    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(TITLE).getText();
    }

    public int getItemCount() {
        return driver.findElements(ITEMS).size();
    }

    public List<String> getProductNames() {
        return driver.findElements(ITEM_NAMES).stream().map(WebElement::getText).toList();
    }

    public String getProductPrice(String productName) {
        return productCard(productName).findElement(By.className("inventory_item_price")).getText();
    }

    public void addProduct(String productName) {
        productCard(productName).findElement(By.tagName("button")).click();
    }

    public void removeProduct(String productName) {
        productCard(productName).findElement(By.tagName("button")).click();
    }

    public void openProduct(String productName) {
        productCard(productName).findElement(By.className("inventory_item_name")).click();
    }

    public void sortBy(String option) {
        new Select(driver.findElement(SORT)).selectByValue(option);
    }

    public List<String> getCartProductNames() {
        driver.findElement(CART_LINK).click();
        return new CartPage(driver).getItemNames();
    }

    public String getCartBadgeCount() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        return badges.isEmpty() ? "0" : badges.get(0).getText();
    }

    public void openCart() {
        driver.findElement(CART_LINK).click();
    }

    public void openMenu() {
        driver.findElement(MENU_BUTTON).click();
    }

    public boolean isMenuCloseButtonVisible() {
        return driver.findElement(MENU_CLOSE).isDisplayed();
    }

    public void closeMenu() {
        driver.findElement(MENU_CLOSE).click();
    }

    public void resetAppState() {
        openMenu();
        driver.findElement(RESET_LINK).click();
    }

    public void logout() {
        openMenu();
        driver.findElement(LOGOUT_LINK).click();
    }

    private WebElement productCard(String productName) {
        String xpath = "//div[contains(@class,'inventory_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]";
        return driver.findElement(By.xpath(xpath));
    }
}
