package com.anton.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the saucedemo login page.
 * Keeps the page's locators private, so tests interact with the page
 * only through its public methods.
 */
public class LoginPage
{
    private final WebDriver driver;

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    /**
     * Creates the login page object.
     *
     * @param driver the WebDriver session used to interact with the page
     */
    public LoginPage(final WebDriver driver)
    {
        this.driver = driver;
    }

    /**
     * Enters the username into the username field.
     *
     * @param user username to enter
     */
    public void enterUsername(final String user)
    {
        driver.findElement(username).sendKeys(user);
    }

    /**
     * Enters the password into the password field.
     *
     * @param pass password to enter
     */
    public void enterPassword(final String pass)
    {
        driver.findElement(password).sendKeys(pass);
    }

    /**
     * Clicks the Login button.
     */
    public void clickLogin()
    {
        driver.findElement(loginButton).click();
    }

    /**
     * Logs in with the given credentials: enters both fields and clicks Login.
     *
     * @param user username to enter
     * @param pass password to enter
     */
    public void login(final String user, final String pass)
    {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    /**
     * Returns the text of the error banner shown after a failed login.
     *
     * @return error message text
     */
    public String getErrorMessage()
    {
        return driver.findElement(errorMessage).getText();
    }
}
