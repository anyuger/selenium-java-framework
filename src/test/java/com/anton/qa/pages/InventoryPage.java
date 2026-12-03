package com.anton.qa.pages;

import com.anton.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Locale;

/**
 * Page object for the inventory (Products) page shown after a successful login.
 */
public class InventoryPage extends BasePage
{
    private final By title = By.className("title");
    private final By shoppingCartBadge = By.cssSelector("[data-test='shopping-cart-badge']");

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

    /**
     * Adds the product with the given name to the cart.
     *
     * @param productName visible product name, e.g. "Sauce Labs Backpack"
     */
    public void addProductToCart(final String productName)
    {
        String id = "add-to-cart-" + productName.toLowerCase(Locale.ROOT).replace(" ", "-");
        click(By.id(id));
    }

    /**
     * Returns the number shown on the cart badge.
     *
     * @return cart badge text, e.g. "1"
     */
    public String getCartCount()
    {
        return getText(shoppingCartBadge);
    }
}
