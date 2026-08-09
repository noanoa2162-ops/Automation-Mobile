package clock.pages;

import clock.support.Waits;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public final class ClockMainPage extends BasePage {
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Timer']")
    private WebElement timerTab;

    public ClockMainPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return Waits.visible(driver, timerTab).isDisplayed();
    }

    public void openTimer() {
        Waits.clickable(driver, timerTab).click();
    }
}
