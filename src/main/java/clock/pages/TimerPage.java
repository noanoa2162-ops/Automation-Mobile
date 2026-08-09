package clock.pages;

import clock.support.Waits;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class TimerPage extends BasePage {
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Timer']")
    private WebElement timerButton;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_digit_3")
    private WebElement button3;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_digit_1")
    private WebElement button1;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement timerSetupTime;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Start']")
    private WebElement startButton;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_text")
    private WebElement remainingTime;

    public TimerPage(AndroidDriver driver) {
        super(driver);
    }

    public void open() {
        Waits.clickable(driver, timerButton).click();
    }

    public boolean isLoaded() {
        return Waits.visible(driver, button1).isDisplayed();
    }

    public void enterThirtyOneSeconds() {
        Waits.clickable(driver, button3).click();
        Waits.clickable(driver, button1).click();
    }

    public String configuredTime() {
        return Waits.visible(driver, timerSetupTime).getText();
    }

    public void start() {
        Waits.clickable(driver, startButton).click();
    }

    public void waitForRemainingTime(String expected, Duration timeout) {
        new WebDriverWait(driver, timeout)
                .until(ignored -> expected.equals(remainingTime.getText().trim()));
    }
}
