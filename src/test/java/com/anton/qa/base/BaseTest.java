package com.anton.qa.base;

import com.anton.qa.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
     * Opens a new browser session, headless if configured,
     * and navigates to the application.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp()
    {
        final String baseUrl = ConfigReader.baseUrl();

        final ChromeOptions options = new ChromeOptions();
        if (ConfigReader.headless())
        {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);
        driver.get(baseUrl);
    }

    /**
     * Closes the browser and ends the WebDriver session.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown()
    {
        if (driver != null)
        {
            driver.quit();
        }
    }
}
