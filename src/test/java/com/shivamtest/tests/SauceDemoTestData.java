package com.shivamtest.tests;

final class SauceDemoTestData {
    static final String[][] PRODUCTS = {
        {"Sauce Labs Backpack", "$29.99"},
        {"Sauce Labs Bike Light", "$9.99"},
        {"Sauce Labs Bolt T-Shirt", "$15.99"},
        {"Sauce Labs Fleece Jacket", "$49.99"},
        {"Sauce Labs Onesie", "$7.99"},
        {"Test.allTheThings() T-Shirt (Red)", "$15.99"}
    };

    static final String[][] PRODUCT_PAIRS = {
        {PRODUCTS[0][0], PRODUCTS[1][0]},
        {PRODUCTS[0][0], PRODUCTS[2][0]},
        {PRODUCTS[0][0], PRODUCTS[3][0]},
        {PRODUCTS[1][0], PRODUCTS[4][0]},
        {PRODUCTS[2][0], PRODUCTS[5][0]},
        {PRODUCTS[4][0], PRODUCTS[5][0]}
    };

    private SauceDemoTestData() {
    }
}
