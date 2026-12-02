package com.anton.qa.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Parent class for all page objects.
 * Holds the WebDriver session and a shared explicit wait, and provides
 * helper methods that wait for an element before interacting with it,
 * so individual pages never need Thread.sleep or their own waits.
 */
public abstract class BasePage
{
    // Maximum time, in seconds, to wait for an element before failing.
    private static final int WAIT_DURATION_SECONDS = 10;

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Stores the driver and creates the shared explicit wait.
     * Called by subclasses through super(driver).
     *
     * @param driver the WebDriver session used to interact with the page
     */
    protected BasePage(final WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_DURATION_SECONDS));
    }

    /**
     * Waits until the element is clickable, then clicks it.
     *
     * @param locator locator of the element to click
     */
    protected void click(final By locator)
    {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /**
     * Waits until the element is visible, clears it and types the given text.
     * Clearing first prevents leftover text from being combined with the new value.
     *
     * @param locator locator of the input element
     * @param text    text to type
     */
    protected void type(final By locator, final String text)
    {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Waits until the element is visible and returns its text.
     *
     * @param locator locator of the element to read
     * @return the element's visible text
     */
    protected String getText(final By locator)
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}
