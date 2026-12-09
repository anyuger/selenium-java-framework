package com.anton.qa.tests;

import com.anton.qa.base.BaseTest;
import com.anton.qa.pages.InventoryPage;
import com.anton.qa.pages.LoginPage;
import com.anton.qa.utils.CsvReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Login scenarios for saucedemo: a successful login and error messages
 * for invalid input.
 */
public class LoginTest extends BaseTest
{
    private static final String VALID_LOGINS_CSV = "testdata/valid_logins.csv";
    private static final String INVALID_LOGINS_CSV = "testdata/invalid_logins.csv";
    private static final String INVALID_LOGINS = "invalidLogins";
    private static final String VALID_LOGINS = "validLogins";

    private LoginPage loginPage;

    /**
     * Creates the login page object before each test.
     */
    @BeforeMethod(alwaysRun = true)
    public void initPage()
    {
        loginPage = new LoginPage(driver);
    }

    /**
     * Verifies that each accepted user lands on the Products page.
     *
     * @param user username to enter
     * @param pass password to enter
     */
    @Test(dataProvider = VALID_LOGINS, groups = {"sanity", "regression"})
    public void validLogin(final String user, final String pass)
    {
        loginPage.login(user, pass);

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(inventoryPage.getTitle(),
                "Products",
                "Page title after login for user '" + user + "'");
    }

    /**
     * Verifies the error message shown for each invalid login combination.
     *
     * @param user          username to enter
     * @param pass          password to enter
     * @param expectedError expected error banner text
     */
    @Test(dataProvider = INVALID_LOGINS, groups = "regression")
    public void invalidLoginShowsError(final String user, final String pass, final String expectedError)
    {
        loginPage.login(user, pass);
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Error message for user '" + user + "'");
    }

    /**
     * Supplies valid login data from testdata/valid_logins.csv.
     *
     * @return rows of username and password
     */
    @DataProvider(name = VALID_LOGINS)
    public Object[][] validLogins()
    {
        return CsvReader.readRows(VALID_LOGINS_CSV, 2);
    }

    /**
     * Supplies invalid login data from the CSV file.
     *
     * @return rows of username, password and expected error message
     */
    @DataProvider(name = INVALID_LOGINS)
    public Object[][] invalidLogins()
    {
        return CsvReader.readRows(INVALID_LOGINS_CSV, 3);
    }
}
