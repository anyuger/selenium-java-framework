package com.anton.qa.tests;

import com.anton.qa.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest
{
    @Test
    public void validLogin()
    {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("title")));

        Assert.assertEquals(title.getText(),
                "Products",
                "Page title after login");
    }

    @Test
    public void blankUsernameShowsError()
    {
        driver.findElement(By.id("login-button")).click();

        Assert.assertEquals(driver.findElement(By.cssSelector("[data-test='error']")).getText(),
                "Epic sadface: Username is required",
                "Error message for blank username");
    }

    @Test
    public void invalidUsernameShowsError()
    {
        driver.findElement(By.id("user-name")).sendKeys("invalid username");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Assert.assertEquals(driver.findElement(By.cssSelector("[data-test='error']")).getText(),
                "Epic sadface: Username and password do not match any user in this service",
                "Error message for invalid username");
    }
}
