# Instagram Basic Automation (Java) for Vivo X300

This repository contains a **basic Appium + Java example** for automating simple Instagram actions on Android devices such as **Vivo X300**.

## What it does
- Starts an Appium session on an Android device.
- Opens Instagram.
- Demonstrates helper methods for:
  - Login
  - Like first feed post
  - Follow from a profile
  - Add a comment

## Important notes
- Use only on your own account and test devices.
- Instagram UI and resource IDs can change frequently; you may need to update selectors.
- Automation may violate platform terms if misused.

## Prerequisites
- Java 17+
- Appium Server 2.x running on `http://127.0.0.1:4723`
- Android SDK + `adb`
- Vivo X300 connected with USB debugging enabled
- Instagram installed on the device

## Package/activity defaults used
- `appPackage`: `com.instagram.android`
- `appActivity`: `com.instagram.mainactivity.InstagramMainActivity`

## Run flow
1. Start Appium server.
2. Connect Vivo X300 and verify with:
   ```bash
   adb devices
   ```
3. Set credentials in environment variables:
   ```bash
   export IG_USERNAME='your_username'
   export IG_PASSWORD='your_password'
   ```
4. Run the Java class from your project/IDE.

