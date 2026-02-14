package com.instagram.appium.tests;

import com.instagram.appium.config.DriverFactory;
import com.instagram.appium.utils.MobileActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class InstagramBasicFlowTest {

    private AppiumDriver driver;
    private MobileActions actions;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        driver = DriverFactory.createAndroidDriver();
        actions = new MobileActions(driver);
    }

    @Test(priority = 1)
    public void loginIfNeeded() {
        String username = System.getProperty("instagram.username", "");
        String password = System.getProperty("instagram.password", "");

        if (username.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Pass credentials as -Dinstagram.username and -Dinstagram.password");
        }

        try {
            actions.waitForAnyText("Home");
            return;
        } catch (TimeoutException ignored) {
            // If not already logged in, proceed with login.
        }

        actions.typeById("com.instagram.android:id/login_username", username);
        actions.typeById("com.instagram.android:id/password", password);
        actions.clickById("com.instagram.android:id/button_text"); // Log in

        // Basic assertion that home loaded
        actions.waitForAnyText("Home");
        Assert.assertFalse(driver.findElements(AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"Home\")")).isEmpty(), "Home tab was not visible after login");
    }

    @Test(priority = 2, dependsOnMethods = "loginIfNeeded")
    public void searchAccountAndOpenProfile() {
        String targetAccount = System.getProperty("instagram.target.account", "instagram");

        actions.clickByAccessibilityId("Search and explore");
        actions.clickById("com.instagram.android:id/action_bar_search_edit_text");
        actions.typeById("com.instagram.android:id/action_bar_search_edit_text", targetAccount);
        actions.clickFirstVisibleById("com.instagram.android:id/row_search_user_username");

        Assert.assertTrue(driver.getPageSource().contains(targetAccount),
                "Profile page does not contain target account name: " + targetAccount);
    }

    @Test(priority = 3, dependsOnMethods = "searchAccountAndOpenProfile")
    public void likeFirstPostOnProfile() {
        actions.clickFirstVisibleById("com.instagram.android:id/image_button");

        // Like button accessibility label can vary by locale. You may need to adjust this for your language.
        actions.clickByAccessibilityId("Like");

        // lightweight confirmation signal
        Assert.assertTrue(driver.getPageSource().contains("Liked") || driver.getPageSource().contains("Unlike"),
                "Could not verify post was liked.");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
