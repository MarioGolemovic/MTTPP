package com.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



public class LoginPage {
    WebDriver driver;

    // Locatori
    By usernameField = By.id("username");
    By passwordField = By.id("password");
    By loginButton = By.cssSelector("button[type='submit']");
    By successMessage = By.cssSelector(".flash.success");
    By errorMessage = By.cssSelector(".flash.error");

    // Konstruktor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Metode za interakciju
    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

public boolean isErrorMessageDisplayed() {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".flash.error")));
        return error.isDisplayed();
    } catch (StaleElementReferenceException | NoSuchElementException | TimeoutException e) {
        return false;
    }
}

public boolean isSuccessMessageDisplayed() {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".flash.success")));
        return success.isDisplayed();
    } catch (TimeoutException | NoSuchElementException e) {
        return false;
    }
}


    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
