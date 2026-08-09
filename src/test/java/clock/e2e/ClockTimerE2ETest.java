package clock.e2e;

import clock.config.MobileTestConfig;
import clock.pages.TimerPage;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("e2e")
final class ClockTimerE2ETest {
    private final MobileTestConfig config = MobileTestConfig.fromEnvironment();
    private AndroidDriver driver;

    @BeforeEach
    void openDriver() throws Exception {
        driver = new AndroidDriver(config.appiumUri().toURL(), config.toOptions());
    }

    @AfterEach
    void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void startsAThirtyOneSecondTimer() {
        TimerPage timer = new TimerPage(driver);

        timer.open();
        assertTrue(timer.isLoaded(), "Timer page did not load");

        timer.enterThirtyOneSeconds();
        assertEquals("00h 00m 31s", timer.configuredTime());

        timer.start();
        timer.waitForRemainingTime("1", Duration.ofSeconds(35));
    }
}
