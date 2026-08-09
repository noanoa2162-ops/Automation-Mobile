# Android Clock Test Automation

An Appium and Java test project for the Google Clock timer flow on Android. It uses the Page Object Model, explicit waits, W3C touch actions, environment-driven device capabilities, and JUnit 5.

Originally developed in March 2026. Configuration hardening, deterministic waits, unit tests, CI, and portfolio documentation were added in August 2026.

## Automated scenario

The end-to-end test:

1. Opens the Timer area in Google Clock.
2. Enters a 31-second timer.
3. Verifies the configured duration.
4. Starts the timer.
5. Waits until one second remains.

The original project supplied the Appium driver setup, timer locators, page objects, explicit-wait helper, swipe gesture, and timer scenario. The portfolio hardening retained that behavior while removing fixed sleeps and moving machine-specific capabilities into environment variables.

## Stack

- Java 17
- Appium Java Client and UiAutomator2
- Selenium WebDriver
- JUnit 5
- Maven
- GitHub Actions

## Local requirements

The E2E scenario needs infrastructure that is intentionally not hidden inside CI:

- Android emulator or device with Google Clock installed
- Appium 2 server
- UiAutomator2 driver
- Java 17 and Maven

Default values target an Android 15 emulator named `emulator-5554` and Appium at `http://127.0.0.1:4723`.

Optional environment variables:

| Variable | Default |
|---|---|
| `APPIUM_URL` | `http://127.0.0.1:4723` |
| `ANDROID_DEVICE_NAME` | `emulator-5554` |
| `ANDROID_PLATFORM_VERSION` | `15` |
| `CLOCK_APP_PACKAGE` | `com.google.android.deskclock` |
| `CLOCK_APP_ACTIVITY` | `com.android.deskclock.DeskClock` |

## Run

Unit tests and compilation do not need an emulator:

```bash
mvn verify
```

Run the Appium scenario after starting the emulator and Appium server:

```bash
mvn -Pe2e test
```

## CI scope

GitHub Actions compiles the full project and runs the configuration tests. The emulator-dependent test is compiled but excluded from hosted CI; it is run locally with the `e2e` Maven profile. This separation keeps CI deterministic while preserving a real mobile automation scenario.
