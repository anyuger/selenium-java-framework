package com.anton.qa.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * Parent class for all UI tests.
 * Starts a fresh Chrome browser before each test and closes it afterwards,
 * so tests stay independent of each other.
 */
public class BaseTest
{
    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Opens a new browser session and navigates to the application.
     */
    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com");
    }

    /**
     * Closes the browser and ends the WebDriver session.
     */
    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }
}
