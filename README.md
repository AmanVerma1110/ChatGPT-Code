# Instagram Login Automation (Java + Appium on Android)

This repository provides a ready-to-run Appium Java test that demonstrates how to automate login in the Instagram Android app.

## What is included

- `pom.xml` with Appium + Selenium + TestNG dependencies
- `src/test/java/com/example/InstagramLoginTest.java` with end-to-end login automation flow

## Prerequisites

1. Java 11+
2. Maven 3.8+
3. Appium Server 2.x running (default URL: `http://127.0.0.1:4723`)
4. Android phone connected via USB with:
   - Developer options enabled
   - USB debugging enabled
5. Instagram app installed on the device

## Configure device/app capabilities

In `InstagramLoginTest.java`, update these values:

- `deviceName`
- `udid`
- `appPackage`
- `appActivity`

Current defaults:

- `appPackage`: `com.instagram.android`
- `appActivity`: `com.instagram.mainactivity.InstagramMainActivity`

> Depending on Instagram app updates, activity names and UI selectors may change.

## Set credentials safely

Provide credentials as environment variables:

```bash
export IG_USERNAME='your_username'
export IG_PASSWORD='your_password'
```

On PowerShell:

```powershell
$env:IG_USERNAME='your_username'
$env:IG_PASSWORD='your_password'
```

## Run

```bash
mvn test
```

## Notes

- If two-factor authentication or security challenge appears, manual intervention may be required.
- For production-grade tests, store secrets in a vault/CI secret manager and avoid logging sensitive values.
