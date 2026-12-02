package com.anton.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page object for the inventory (Products) page shown after a successful login.
 */
public class InventoryPage
{
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.className("title");

    /**
     * Creates the inventory page object.
     *
     * @param driver the WebDriver session used to interact with the page
     */
    public InventoryPage(final WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Returns the page title once it is visible, waiting up to 10 seconds.
     * Waits for the element itself, not for the URL: the URL changes before
     * the React page finishes rendering, which made earlier tests flaky.
     *
     * @return the page title text
     */
    public String getTitle()
    {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        title)).getText();
    }
}
