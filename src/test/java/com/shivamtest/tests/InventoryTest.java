package com.shivamtest.tests;

import com.shivamtest.pages.InventoryPage;
import com.shivamtest.pages.ProductDetailsPage;
import java.util.ArrayList;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class InventoryTest extends AuthenticatedTest {
    @DataProvider(name = "products")
    public Object[][] products() {
        return SauceDemoTestData.PRODUCTS;
    }

    @DataProvider(name = "sortOptions")
    public Object[][] sortOptions() {
        return new Object[][] {
            {"az", "Sauce Labs Backpack", "Test.allTheThings() T-Shirt (Red)"},
            {"za", "Test.allTheThings() T-Shirt (Red)", "Sauce Labs Backpack"},
            {"lohi", "Sauce Labs Onesie", "Sauce Labs Fleece Jacket"},
            {"hilo", "Sauce Labs Fleece Jacket", "Sauce Labs Onesie"}
        };
    }

    @DataProvider(name = "productPairs")
    public Object[][] productPairs() {
        return SauceDemoTestData.PRODUCT_PAIRS;
    }

    @DataProvider(name = "mainPageChecks")
    public Object[][] mainPageChecks() {
        return new Object[][] {
            {"title", "Products"},
            {"itemCount", "6"}
        };
    }

    @DataProvider(name = "menuChecks")
    public Object[][] menuChecks() {
        return new Object[][] {{"open"}, {"close"}};
    }

    @Test(dataProvider = "products")
    public void catalogShowsProductAndPrice(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        Assert.assertTrue(inventory.getProductNames().contains(productName));
        Assert.assertEquals(inventory.getProductPrice(productName), expectedPrice);
    }

    @Test(dataProvider = "products")
    public void productDetailsMatchCatalog(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.openProduct(productName);

        ProductDetailsPage details = new ProductDetailsPage(getDriver());
        Assert.assertEquals(details.getName(), productName);
        Assert.assertEquals(details.getPrice(), expectedPrice);
        details.backToProducts();
        Assert.assertEquals(inventory.getTitle(), "Products");
    }

    @Test(dataProvider = "sortOptions")
    public void productsCanBeSorted(String sortOption, String first, String last) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.sortBy(sortOption);

        List<String> names = inventory.getProductNames();
        Assert.assertEquals(names.get(0), first);
        Assert.assertEquals(names.get(names.size() - 1), last);
    }

    @Test(dataProvider = "products")
    public void addingProductUpdatesCartBadge(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(productName);
        Assert.assertEquals(inventory.getCartBadgeCount(), "1");
    }

    @Test(dataProvider = "products")
    public void removingProductClearsCartBadge(String productName, String expectedPrice) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(productName);
        inventory.removeProduct(productName);
        Assert.assertEquals(inventory.getCartBadgeCount(), "0");
    }

    @Test(dataProvider = "mainPageChecks")
    public void mainInventoryPageShowsExpectedContent(String check, String expected) {
        InventoryPage inventory = loginAsStandardUser();
        if (check.equals("title")) {
            Assert.assertEquals(inventory.getTitle(), expected);
        } else {
            Assert.assertEquals(Integer.toString(inventory.getItemCount()), expected);
        }
    }

    @Test
    public void resettingAppClearsCartState() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(SauceDemoTestData.PRODUCTS[0][0]);
        inventory.resetAppState();
        Assert.assertEquals(inventory.getCartBadgeCount(), "0");
    }

    @Test
    public void loggingOutReturnsToLoginPage() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.logout();
        Assert.assertTrue(getDriver().getCurrentUrl().equals("https://www.saucedemo.com/"));
    }

    @Test(dataProvider = "menuChecks")
    public void inventoryMenuCanOpenAndClose(String action) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.openMenu();
        Assert.assertTrue(inventory.isMenuCloseButtonVisible());
        if (action.equals("close")) {
            inventory.closeMenu();
            Assert.assertEquals(inventory.getTitle(), "Products");
        }
    }

    @Test(dataProvider = "productPairs")
    public void cartPreservesSelectedProductPair(String firstProduct, String secondProduct) {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addProduct(firstProduct);
        inventory.addProduct(secondProduct);
        inventory.openCart();

        List<String> expected = new ArrayList<>(List.of(firstProduct, secondProduct));
        Assert.assertEquals(new com.shivamtest.pages.CartPage(getDriver()).getItemNames(), expected);
    }
}
