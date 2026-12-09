package com.anton.qa.tests;

import com.anton.qa.base.BaseTest;
import com.anton.qa.pages.InventoryPage;
import com.anton.qa.pages.LoginPage;
import com.anton.qa.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Cart scenarios for saucedemo.
 */
public class CartTest extends BaseTest
{
    private static final String PRODUCT_ONE = "Sauce Labs Backpack";
    private static final String PRODUCT_TWO = "Sauce Labs Fleece Jacket";

    /**
     * Verifies that the cart badge counts each product added to the cart.
     */
    @Test(groups = {"sanity", "regression"})
    public void addingProductUpdatesCartBadge()
    {
        new LoginPage(driver).login(ConfigReader.standardUsername(),
                                    ConfigReader.standardPassword());

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.addProductToCart(PRODUCT_ONE);
        Assert.assertEquals(inventoryPage.getCartCount(),
                "1", "Cart badge after adding one product");

        inventoryPage.addProductToCart(PRODUCT_TWO);
        Assert.assertEquals(inventoryPage.getCartCount(),
                "2", "Cart badge after adding two products");
    }
}
