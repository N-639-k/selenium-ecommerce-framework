package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By username = By.id("user-name");
    private By password = By.id("password");
    private By loginBtn = By.id("login-button");

    // popup / modal OK button (after login)
    private By popupOkBtn = By.xpath("//button[text()='OK']");

    public void login(String user, String pass) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();

        handlePopupIfPresent();
    }

    private void handlePopupIfPresent() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(popupOkBtn)).click();
            System.out.println("Popup handled successfully");
        } catch (WebDriverException e) {
            System.out.println("No popup appeared");
        }
    }
}

