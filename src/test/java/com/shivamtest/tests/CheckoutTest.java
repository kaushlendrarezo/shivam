package com.shivamtest.tests;

import com.shivamtest.pages.CartPage;
import com.shivamtest.pages.CheckoutPage;
import com.shivamtest.pages.InventoryPage;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CheckoutTest extends AuthenticatedTest {
    @DataProvider(name = "missingInformation")
    public Object[][] missingInformation() {
        return new Object[][] {
            {"", "", "", "Error: First Name is required"},
            {"Shivam", "", "", "Error: Last Name is required"},
            {"Shivam", "Singh", "", "Error: Postal Code is required"},
            {"", "Singh", "", "Error: First Name is required"},
            {"", "", "12345", "Error: First Name is required"},
            {"Shivam", "", "12345", "Error: Last Name is required"},
            {"", "Singh", "12345", "Error: First Name is required"}
        };
    }

    @DataProvider(name = "products")
    public Object[][] products() {
        return SauceDemoTestData.PRODUCTS;
    }

    @DataProvider(name = "shippingInformation")
    public Object[][] shippingInformation() {
        return new Object[][] {
            {"Shivam", "Singh", "6789"},
            {"A", "B", "0"},
            {"Nina", "Doe", "90210"},
            {"Test-Name", "O'Neil", "AB-123"}
        };
    }

    @DataProvider(name = "productPairsForTotals")
    public Object[][] productPairsForTotals() {
        return new Object[][] {
            SauceDemoTestData.PRODUCT_PAIRS[0],
            SauceDemoTestData.PRODUCT_PAIRS[1],
            SauceDemoTestData.PRODUCT_PAIRS[2]
        };
    }

    @Test(dataProvider = "missingInformation")
    public void checkoutRequiresAllShippingFields(String firstName, String lastName,
            String postalCode, String expectedError) {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        checkout.enterCustomerInformation(firstName, lastName, postalCode);
        checkout.continueCheckout();
        Assert.assertEquals(checkout.getErrorMessage(), expectedError);
    }

    @Test(dataProvider = "products")
    public void checkoutSummaryContainsSelectedProduct(String productName, String expectedPrice) {
        CheckoutPage checkout = startCheckout(productName);
        enterValidInformation(checkout);
        checkout.continueCheckout();
        Assert.assertEquals(checkout.getItemNames(), List.of(productName));
    }

    @Test(dataProvider = "products")
    public void orderCanBeCompletedForProduct(String productName, String expectedPrice) {
        CheckoutPage checkout = startCheckout(productName);
        enterValidInformation(checkout);
        checkout.continueCheckout();
        checkout.finishOrder();
        Assert.assertEquals(checkout.getCompletionMessage(), "Thank you for your order!");
    }

    @Test
    public void cancelFromInformationReturnsToCart() {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        checkout.cancel();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/cart.html"));
    }

    @Test(dataProvider = "shippingInformation")
    public void checkoutAcceptsNonemptyShippingInformation(String firstName, String lastName,
            String postalCode) {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        checkout.enterCustomerInformation(firstName, lastName, postalCode);
        checkout.continueCheckout();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/checkout-step-two.html"));
    }

    @Test(dataProvider = "productPairsForTotals")
    public void orderTotalEqualsSubtotalPlusTax(String firstProduct, String secondProduct) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(firstProduct);
        inventory.addProduct(secondProduct);
        inventory.openCart();
        CartPage cart = new CartPage(getDriver());
        cart.checkout();

        CheckoutPage checkout = new CheckoutPage(getDriver());
        enterValidInformation(checkout);
        checkout.continueCheckout();
        Assert.assertEquals(checkout.getTotal(), checkout.getSubtotal() + checkout.getTax(), 0.01);
    }

    @Test
    public void cancelFromOverviewReturnsToInventory() {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        enterValidInformation(checkout);
        checkout.continueCheckout();
        checkout.cancel();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test
    public void cartQuantityIsOneForSingleProduct() {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        checkout.cancel();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/cart.html"));
        Assert.assertEquals(new CartPage(getDriver())
                .getItemQuantity(SauceDemoTestData.PRODUCTS[0][0]), "1");
    }

    @Test
    public void backHomeAfterCompletionReturnsToInventory() {
        CheckoutPage checkout = startCheckout(SauceDemoTestData.PRODUCTS[0][0]);
        enterValidInformation(checkout);
        checkout.continueCheckout();
        checkout.finishOrder();
        checkout.backHome();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/inventory.html"));
    }

    private CheckoutPage startCheckout(String productName) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(productName);
        inventory.openCart();
        new CartPage(getDriver()).checkout();
        return new CheckoutPage(getDriver());
    }

    private void enterValidInformation(CheckoutPage checkout) {
        checkout.enterCustomerInformation("Shivam", "Singh", "6789");
    }
}
