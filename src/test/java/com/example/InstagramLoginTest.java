package com.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class InstagramLoginTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("AndroidDevice")
                .setUdid("YOUR_DEVICE_UDID")
                .setAppPackage("com.instagram.android")
                .setAppActivity("com.instagram.mainactivity.InstagramMainActivity")
                .autoGrantPermissions();

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void loginToInstagram() {
        String username = System.getenv("IG_USERNAME");
        String password = System.getenv("IG_PASSWORD");

        Assert.assertNotNull(username, "Set IG_USERNAME environment variable.");
        Assert.assertNotNull(password, "Set IG_PASSWORD environment variable.");

        closeSaveLoginInfoPromptIfVisible();

        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@text='Phone number, username or email' or @content-desc='Phone number, username or email']")
        ));
        usernameField.sendKeys(username);

        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@text='Password' or @content-desc='Password']")
        ));
        passwordField.sendKeys(password);

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Log in\")")
        ));
        loginButton.click();

        By homeFeedLocator = By.xpath("//*[@content-desc='Home' or @text='Home']");
        WebElement homeTab = wait.until(ExpectedConditions.visibilityOfElementLocated(homeFeedLocator));
        Assert.assertTrue(homeTab.isDisplayed(), "Login may have failed: Home tab not visible.");
    }

    private void closeSaveLoginInfoPromptIfVisible() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement notNowButton = shortWait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Not now\")")
            ));
            notNowButton.click();
        } catch (TimeoutException ignored) {
            // Prompt did not appear; continue.
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
