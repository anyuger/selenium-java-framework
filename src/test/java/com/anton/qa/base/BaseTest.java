package com.anton.qa.base;

import com.anton.qa.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Parent class for all UI tests.
 * Starts a fresh Chrome browser before each test and closes it afterwards,
 * so tests stay independent of each other.
 */
public class BaseTest
{
    protected WebDriver driver;

    /**
     * Opens a new browser session and navigates to the application.
     */
    @BeforeMethod
    public void setUp()
    {
        final String baseUrl = ConfigReader.baseUrl();
        driver = new ChromeDriver();
        driver.get(baseUrl);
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
