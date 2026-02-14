package com.instagram.appium.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileActions {
    private final AppiumDriver driver;
    private final WebDriverWait wait;

    public MobileActions(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickById(String id) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id(id))).click();
    }

    public void typeById(String id, String value) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id(id)));
        input.clear();
        input.sendKeys(value);
    }

    public void clickByAccessibilityId(String accessibilityId) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId(accessibilityId))).click();
    }

    public void typeByXPath(String xpath, String value) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        input.clear();
        input.sendKeys(value);
    }

    public void clickFirstVisibleById(String id) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id(id)));
        driver.findElements(AppiumBy.id(id)).stream().findFirst().ifPresent(WebElement::click);
    }

    public void waitForAnyText(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + text + "\")"
        )));
    }
}
