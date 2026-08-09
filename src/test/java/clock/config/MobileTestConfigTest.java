package clock.config;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

final class MobileTestConfigTest {
    @Test
    void usesDocumentedDefaults() {
        MobileTestConfig config = MobileTestConfig.from(Map.of());

        assertEquals("http://127.0.0.1:4723", config.appiumUri().toString());
        assertEquals("emulator-5554", config.deviceName());
        assertEquals("15", config.platformVersion());
        assertEquals("com.google.android.deskclock", config.appPackage());
        assertEquals("com.android.deskclock.DeskClock", config.appActivity());
    }

    @Test
    void appliesEnvironmentOverrides() {
        MobileTestConfig config = MobileTestConfig.from(Map.of(
                "APPIUM_URL", "http://localhost:4725/wd/hub",
                "ANDROID_DEVICE_NAME", "Pixel_8_API_35",
                "ANDROID_PLATFORM_VERSION", "16",
                "CLOCK_APP_PACKAGE", "example.clock",
                "CLOCK_APP_ACTIVITY", "example.clock.Main"));

        assertEquals("http://localhost:4725/wd/hub", config.appiumUri().toString());
        assertEquals("Pixel_8_API_35", config.deviceName());
        assertEquals("16", config.platformVersion());
        assertEquals("example.clock", config.appPackage());
        assertEquals("example.clock.Main", config.appActivity());
    }

    @Test
    void rejectsNonHttpAppiumUrls() {
        assertThrows(
                IllegalArgumentException.class,
                () -> MobileTestConfig.from(Map.of("APPIUM_URL", "file:///tmp/appium")));
    }
}
