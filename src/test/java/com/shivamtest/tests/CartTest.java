package com.shivamtest.tests;

import com.shivamtest.pages.CartPage;
import com.shivamtest.pages.InventoryPage;
import java.util.ArrayList;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CartTest extends AuthenticatedTest {
    @DataProvider(name = "products")
    public Object[][] products() {
        return SauceDemoTestData.PRODUCTS;
    }

    @DataProvider(name = "productPairs")
    public Object[][] productPairs() {
        return SauceDemoTestData.PRODUCT_PAIRS;
    }

    @Test(dataProvider = "products")
    public void addedProductAppearsInCart(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(productName);
        inventory.openCart();

        CartPage cart = new CartPage(getDriver());
        Assert.assertEquals(cart.getItemCount(), 1);
        Assert.assertEquals(cart.getItemNames(), List.of(productName));
    }

    @Test(dataProvider = "products")
    public void productCanBeRemovedFromCart(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(productName);
        inventory.openCart();

        CartPage cart = new CartPage(getDriver());
        cart.removeProduct(productName);
        Assert.assertEquals(cart.getItemCount(), 0);
    }

    @Test(dataProvider = "productPairs")
    public void cartRetainsBothSelectedProducts(String firstProduct, String secondProduct) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(firstProduct);
        inventory.addProduct(secondProduct);
        inventory.openCart();

        CartPage cart = new CartPage(getDriver());
        Assert.assertEquals(cart.getItemCount(), 2);
        Assert.assertEquals(cart.getItemNames(),
                new ArrayList<>(List.of(firstProduct, secondProduct)));
    }

    @Test
    public void continueShoppingReturnsToInventory() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.openCart();
        new CartPage(getDriver()).continueShopping();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test
    public void checkoutCanBeStartedFromCart() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(SauceDemoTestData.PRODUCTS[0][0]);
        inventory.openCart();
        new CartPage(getDriver()).checkout();
        Assert.assertTrue(getDriver().getCurrentUrl().endsWith("/checkout-step-one.html"));
    }
}
