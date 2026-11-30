package com.anton.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest
{
    WebDriver driver;

    @BeforeMethod
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com");
    }

    @Test
    public void validLogin()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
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

    @AfterMethod
    public void tearDown()
    {
        driver.quit();
    }
}
