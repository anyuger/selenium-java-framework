package com.anton.qa.tests;

import com.anton.qa.base.BaseTest;
import com.anton.qa.pages.InventoryPage;
import com.anton.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Login scenarios for saucedemo: a successful login and error messages
 * for invalid input.
 */
public class LoginTest extends BaseTest
{
    private LoginPage loginPage;

    /**
     * Creates the login page object before each test.
     */
    @BeforeMethod
    public void initPage()
    {
        loginPage = new LoginPage(driver);
    }

    /**
     * Verifies that a valid user lands on the Products page.
     */
    @Test
    public void validLogin()
    {
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(inventoryPage.getTitle(),
                "Products",
                "Page title after login");
    }

    /**
     * Verifies the error message when Login is clicked with an empty username.
     */
    @Test
    public void blankUsernameShowsError()
    {
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username is required",
                "Error message for blank username");
    }

    /**
     * Verifies the error message for a username that does not exist.
     */
    @Test
    public void invalidUsernameShowsError()
    {
        loginPage.login("invalid-user", "secret_sauce");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service",
                "Error message for invalid username");
    }
}
