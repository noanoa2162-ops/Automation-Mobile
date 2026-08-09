package clock.config;

import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.time.Duration;
import java.util.Map;

public record MobileTestConfig(
        URI appiumUri,
        String deviceName,
        String platformVersion,
        String appPackage,
        String appActivity) {

    public static MobileTestConfig fromEnvironment() {
        return from(System.getenv());
    }

    static MobileTestConfig from(Map<String, String> environment) {
        URI appiumUri = parseHttpUri(value(environment, "APPIUM_URL", "http://127.0.0.1:4723"));

        return new MobileTestConfig(
                appiumUri,
                value(environment, "ANDROID_DEVICE_NAME", "emulator-5554"),
                value(environment, "ANDROID_PLATFORM_VERSION", "15"),
                value(environment, "CLOCK_APP_PACKAGE", "com.google.android.deskclock"),
                value(environment, "CLOCK_APP_ACTIVITY", "com.android.deskclock.DeskClock"));
    }

    public UiAutomator2Options toOptions() {
        return new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setAutomationName("UiAutomator2")
                .setPlatformName("Android")
                .setPlatformVersion(platformVersion)
                .setAppPackage(appPackage)
                .setAppActivity(appActivity)
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(150));
    }

    private static String value(Map<String, String> environment, String key, String fallback) {
        String configured = environment.get(key);
        return configured == null || configured.isBlank() ? fallback : configured.trim();
    }

    private static URI parseHttpUri(String rawValue) {
        URI uri;
        try {
            uri = URI.create(rawValue);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("APPIUM_URL must be a valid HTTP or HTTPS URL", exception);
        }

        if (!("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                || uri.getHost() == null) {
            throw new IllegalArgumentException("APPIUM_URL must be a valid HTTP or HTTPS URL");
        }

        return uri;
    }
}
