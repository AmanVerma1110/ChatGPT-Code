# Instagram Appium Automation (Java) for vivo X Fold 5

This project gives you a Java + Appium starter to automate **basic Instagram actions** on your vivo X Fold 5 Android device:

1. Login (if needed)
2. Search account
3. Open profile
4. Like first post

## Required dependencies/libraries

Managed in `pom.xml`:

- `io.appium:java-client`
- `org.testng:testng`
- `org.slf4j:slf4j-simple`
- Maven Surefire plugin (to run TestNG suite)

## Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 18+
- Appium Server 2.x installed globally
- Android SDK + platform-tools (`adb`)
- Instagram installed and opened at least once on the phone
- USB debugging enabled on vivo X Fold 5

## Device setup

```bash
adb devices
```

Copy your device serial and run tests with `-Ddevice.udid=<YOUR_SERIAL>`.

## Start Appium server

```bash
appium --base-path / --port 4723
```

## Run the automation

```bash
mvn -q test \
  -Dappium.server.url=http://127.0.0.1:4723 \
  -Ddevice.udid=<YOUR_VIVO_UDID> \
  -Dinstagram.username=<YOUR_USERNAME> \
  -Dinstagram.password=<YOUR_PASSWORD> \
  -Dinstagram.target.account=instagram
```

## Notes

- Instagram UI locators can change often. If any step fails, inspect current IDs/accessibility labels via Appium Inspector.
- Accessibility labels like `Like` can differ by language. Update in the test if your device language is not English.
- Keep this for personal testing/learning and follow Instagram terms/policies.
