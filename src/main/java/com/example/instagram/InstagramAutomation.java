package com.example.instagram;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;

/**
 * Basic Instagram automation example for Android devices (e.g., Vivo X300).
 *
 * IMPORTANT:
 * - For educational/testing use on your own account and devices.
 * - Update selectors as Instagram UI changes.
 */
public class InstagramAutomation {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(15);
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public InstagramAutomation(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_WAIT);
    }

    public static void main(String[] args) throws Exception {
        String username = System.getenv("IG_USERNAME");
        String password = System.getenv("IG_PASSWORD");

        if (isBlank(username) || isBlank(password)) {
            throw new IllegalArgumentException("Set IG_USERNAME and IG_PASSWORD environment variables.");
        }

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("Vivo X300")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.instagram.android")
                .setAppActivity("com.instagram.mainactivity.InstagramMainActivity")
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        URI appiumServer = URI.create("http://127.0.0.1:4723");

        try (AndroidDriver driver = new AndroidDriver(appiumServer.toURL(), options)) {
            InstagramAutomation bot = new InstagramAutomation(driver);

            bot.login(username, password);
            bot.likeFirstFeedPost();
            bot.followProfile("instagram");
            bot.commentOnFirstPost("Nice post! 🔥");
        }
    }

    public void login(String username, String password) {
        typeIfVisible(AppiumBy.accessibilityId("Username"), username);
        typeIfVisible(AppiumBy.accessibilityId("Password"), password);

        By loginBtn = AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.Button\").textContains(\"Log in\")");
        clickIfVisible(loginBtn);

        // Dismiss potential save-login popup if it appears.
        dismissOptionalTextButton("Not now");
    }

    public void likeFirstFeedPost() {
        By likeButton = AppiumBy.accessibilityId("Like");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(likeButton));
        btn.click();
    }

    public void followProfile(String profileUsername) {
        // Open search tab
        clickIfVisible(AppiumBy.accessibilityId("Search and explore"));

        By searchBox = AppiumBy.className("android.widget.EditText");
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.click();
        box.clear();
        box.sendKeys(profileUsername);

        // Tap the first result row
        By firstResult = AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.TextView\").textContains(\"" + profileUsername + "\")");
        clickIfVisible(firstResult);

        // Follow if visible
        By followButton = AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.Button\").textContains(\"Follow\")");
        clickIfVisible(followButton);
    }

    public void commentOnFirstPost(String commentText) {
        // Return to home
        clickIfVisible(AppiumBy.accessibilityId("Home"));

        // Open comment field on first visible post
        clickIfVisible(AppiumBy.accessibilityId("Comment"));

        By commentInput = AppiumBy.className("android.widget.EditText");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(commentInput));
        input.sendKeys(commentText);

        By postButton = AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.Button\").textContains(\"Post\")");
        clickIfVisible(postButton);
    }

    private void clickIfVisible(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        ((RemoteWebElement) element).click();
    }

    private void typeIfVisible(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }

    private void dismissOptionalTextButton(String text) {
        try {
            By locator = AppiumBy.androidUIAutomator(
                    "new UiSelector().className(\"android.widget.Button\").textContains(\"" + text + "\")");
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
            if (!driver.findElements(locator).isEmpty()) {
                driver.findElement(locator).click();
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
