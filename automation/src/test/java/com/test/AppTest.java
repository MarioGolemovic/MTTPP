package com.test;

import com.test.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;
import org.testng.Assert;

public class AppTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup(); // automatski skida driver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login"); // testna stranica
        loginPage = new LoginPage(driver);
    }

    // 1️⃣ Test - ispravan login
    @Test
    public void testValidLogin() {
        loginPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.isSuccessMessageDisplayed(), "Login should succeed");
    }

    // 2️⃣ Test - pogrešan password
    @Test
    public void testInvalidPassword() {
        loginPage.login("tomsmith", "WrongPassword!");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should appear");
    }

    // 3️⃣ Test - prazno polje username
    @Test
    public void testEmptyUsername() {
        loginPage.login("", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error for empty username should appear");
    }

    // 4️⃣ Test - prazno polje password
    @Test
    public void testEmptyPassword() {
        loginPage.login("tomsmith", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error for empty password should appear");
    }

    // 5️⃣ Test - oba polja prazna
    @Test
    public void testEmptyUsernameAndPassword() {
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error for empty credentials should appear");
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}

