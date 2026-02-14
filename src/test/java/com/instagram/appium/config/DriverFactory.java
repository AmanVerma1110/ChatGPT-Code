package com.instagram.appium.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.AndroidMobileCapabilityType;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static AppiumDriver createAndroidDriver() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "Android");
        capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2");
        capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "vivo X Fold 5");

        // Use "adb devices" and set your phone serial here (e.g., 1234567890ABCDEF)
        capabilities.setCapability(MobileCapabilityType.UDID,
                System.getProperty("device.udid", "REPLACE_WITH_YOUR_VIVO_UDID"));

        // Instagram Android package/activity
        capabilities.setCapability(AndroidMobileCapabilityType.APP_PACKAGE, "com.instagram.android");
        capabilities.setCapability(AndroidMobileCapabilityType.APP_ACTIVITY, "com.instagram.mainactivity.MainActivity");

        // Keep session stable during long waits
        capabilities.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, Duration.ofSeconds(240).toSeconds());
        capabilities.setCapability(MobileCapabilityType.NO_RESET, true);

        URL appiumServer = new URL(System.getProperty("appium.server.url", "http://127.0.0.1:4723"));
        return new AndroidDriver(appiumServer, capabilities);
    }
}
