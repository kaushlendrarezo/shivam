package com.shivamtest.pages;

import com.shivamtest.utils.WaitUtils;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private static final String URL = "https://www.saucedemo.com/";
    private static final By USERNAME = By.cssSelector("[data-test='username']");
    private static final By PASSWORD = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-button']");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By INVENTORY_ITEM = By.className("inventory_item");

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() {
        driver.get(URL);
        return this;
    }

    public void loginAs(String username, String password) {
        driver.findElement(USERNAME).sendKeys(username);
        driver.findElement(PASSWORD).sendKeys(password);
        WaitUtils.click(driver, LOGIN_BUTTON);
        waitForLoginResult();
    }

    public void login(String username, String password) {
        driver.findElement(USERNAME).clear();
        driver.findElement(USERNAME).sendKeys(username);
        driver.findElement(PASSWORD).clear();
        driver.findElement(PASSWORD).sendKeys(password);
        WaitUtils.click(driver, LOGIN_BUTTON);
        waitForLoginResult();
    }

    public String getErrorMessage() {
        return driver.findElement(ERROR_MESSAGE).getText();
    }

    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().endsWith("/inventory.html");
    }

    private void waitForLoginResult() {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(d ->
                !d.findElements(ERROR_MESSAGE).isEmpty()
                        || (d.getCurrentUrl().endsWith("/inventory.html")
                                && !d.findElements(INVENTORY_ITEM).isEmpty()));
    }
}
