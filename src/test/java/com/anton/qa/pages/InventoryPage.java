package com.anton.qa.pages;

import com.anton.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the inventory (Products) page shown after a successful login.
 */
public class InventoryPage extends BasePage
{
    private final By title = By.className("title");

    /**
     * Creates the inventory page object.
     *
     * @param driver the WebDriver session used to interact with the page
     */
    public InventoryPage(final WebDriver driver)
    {
        super(driver);
    }

    /**
     * Returns the page title once it is visible.
     * Waits for the title element rather than the URL change: the URL updates
     * before the React page finishes rendering, which made earlier tests flaky.
     *
     * @return the page title text
     */
    public String getTitle()
    {
        return getText(title);
    }
}
