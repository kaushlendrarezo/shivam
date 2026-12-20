package com.shivamtest.tests;

import com.shivamtest.pages.InventoryPage;
import com.shivamtest.pages.LoginPage;

abstract class AuthenticatedTest extends BaseTest {
    protected static final String USERNAME = "standard_user";
    protected static final String PASSWORD = "secret_sauce";

    protected InventoryPage loginAsStandardUser() {
        new LoginPage(getDriver()).login(USERNAME, PASSWORD);
        return new InventoryPage(getDriver());
    }
}
