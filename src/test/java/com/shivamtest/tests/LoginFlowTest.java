package com.shivamtest.tests;

import com.shivamtest.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginFlowTest extends BaseTest {
    @DataProvider(name = "loginScenarios")
    public Object[][] loginScenarios() {
        return new Object[][] {
            {"standard_user", "secret_sauce", true, ""},
            {"", "", false, "Epic sadface: Username is required"},
            {"", "secret_sauce", false, "Epic sadface: Username is required"},
            {"standard_user", "", false, "Epic sadface: Password is required"},
            {"invalid_user", "secret_sauce", false,
                    "Epic sadface: Username and password do not match any user in this service"},
            {"standard_user", "wrong_password", false,
                    "Epic sadface: Username and password do not match any user in this service"},
            {"locked_out_user", "secret_sauce", false,
                    "Epic sadface: Sorry, this user has been locked out."},
            {"problem_user", "secret_sauce", true, ""},
            {"performance_glitch_user", "secret_sauce", true, ""},
            {"error_user", "secret_sauce", true, ""}
        };
    }

    @Test(dataProvider = "loginScenarios")
    public void loginShowsExpectedResult(String username, String password, boolean successful,
            String expectedError) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        if (successful) {
            Assert.assertTrue(loginPage.isLoginSuccessful());
        } else {
            Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
        }
    }
}
