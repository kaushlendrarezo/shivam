package com.shivamtest.pages;

import com.shivamtest.utils.WaitUtils;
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
    private static final By CART_ITEMS = By.className("cart_item");
    private static final By CHECKOUT = By.id("checkout");
    private static final By USERNAME = By.cssSelector("[data-test='username']");

    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return WaitUtils.visible(driver, TITLE).getText();
    }

    public int getItemCount() {
        WaitUtils.elementCount(driver, ITEMS, 6);
        return driver.findElements(ITEMS).size();
    }

    public List<String> getProductNames() {
        WaitUtils.elementCount(driver, ITEM_NAMES, 6);
        return driver.findElements(ITEM_NAMES).stream().map(WebElement::getText).toList();
    }

    public String getProductPrice(String productName) {
        return WaitUtils.visible(driver,
                productCardLocator(productName, "inventory_item_price")).getText();
    }

    public void addProduct(String productName) {
        int before = getCartBadgeCountInt();
        WaitUtils.click(driver, productButtonLocator(productName));
        WaitUtils.textEquals(driver, CART_BADGE, Integer.toString(before + 1));
    }

    public void removeProduct(String productName) {
        int before = getCartBadgeCountInt();
        WaitUtils.click(driver, productButtonLocator(productName));
        if (before == 1) {
            WaitUtils.elementGone(driver, CART_BADGE);
        } else {
            WaitUtils.textEquals(driver, CART_BADGE, Integer.toString(before - 1));
        }
    }

    public void openProduct(String productName) {
        WaitUtils.click(driver,
                productCardLocator(productName, "inventory_item_name"));
        WaitUtils.visible(driver, By.className("inventory_details_name"));
    }

    public void sortBy(String option) {
        String previousFirstName = driver.findElements(ITEM_NAMES).stream()
                .findFirst()
                .map(WebElement::getText)
                .orElse("");
        new Select(driver.findElement(SORT)).selectByValue(option);
        WaitUtils.selectedValue(driver, SORT, option);
        if (!option.equals("az")) {
            WaitUtils.textChanges(driver, ITEM_NAMES, previousFirstName);
        }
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
        int expectedItems = getCartBadgeCountInt();
        WaitUtils.click(driver, CART_LINK);
        WaitUtils.urlEndsWith(driver, "/cart.html");
        WaitUtils.visible(driver, CHECKOUT);
        if (expectedItems > 0) {
            WaitUtils.elementCount(driver, CART_ITEMS, expectedItems);
        }
    }

    public void openMenu() {
        WaitUtils.click(driver, MENU_BUTTON);
        WaitUtils.visible(driver, MENU_CLOSE);
    }

    public boolean isMenuCloseButtonVisible() {
        return driver.findElement(MENU_CLOSE).isDisplayed();
    }

    public void closeMenu() {
        WaitUtils.click(driver, MENU_CLOSE);
        WaitUtils.elementGone(driver, MENU_CLOSE);
    }

    public void resetAppState() {
        openMenu();
        WaitUtils.click(driver, RESET_LINK);
        WaitUtils.elementGone(driver, CART_BADGE);
    }

    public void logout() {
        openMenu();
        WaitUtils.click(driver, LOGOUT_LINK);
        WaitUtils.visible(driver, USERNAME);
    }

    private WebElement productCard(String productName) {
        return WaitUtils.visible(driver, productCardLocator(productName));
    }

    private By productCardLocator(String productName) {
        return By.xpath(productCardXpath(productName));
    }

    private By productCardLocator(String productName, String childClass) {
        return By.xpath(productCardXpath(productName)
                + "//*[contains(@class,'" + childClass + "')]");
    }

    private By productButtonLocator(String productName) {
        return By.xpath(productCardXpath(productName) + "//button");
    }

    private String productCardXpath(String productName) {
        return "//div[contains(@class,'inventory_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()='" +
                productName + "']]";
    }

    private int getCartBadgeCountInt() {
        List<WebElement> badges = driver.findElements(CART_BADGE);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText());
    }
}
