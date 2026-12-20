package com.shivamtest.tests;

import com.shivamtest.pages.LoginPage;
import com.shivamtest.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWorkbookCanBeReadWithoutSubmittingItsCredentials() throws Exception {
        Object[][] data = ExcelUtils.getData(
                "src/test/java/com/shivamtest/utils/LoginData.xlsx", "Login");

        Assert.assertEquals(data.length, 1);
        Assert.assertEquals(data[0].length, 2);
        Assert.assertFalse(new LoginPage(getDriver()).isLoginSuccessful());
    }
}
