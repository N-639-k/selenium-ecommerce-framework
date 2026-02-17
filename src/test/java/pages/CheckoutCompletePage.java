package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;

public class CheckoutCompletePage {

    WebDriver driver;

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    private By successMsg =
            By.className("complete-header");

    public String getSuccessMessage() {
        return driver.findElement(successMsg).getText();
    }
    public void captureFinalOrder() {
        ScreenshotUtil.capture(driver,"OrderCompleted");
    }
}