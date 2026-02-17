package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotUtil;

import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    private By productTitle = By.className("title");
    private By addToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");

    public void addProductToCart() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(productTitle)
        );

        driver.findElement(addToCartBtn).click();

        // 📸 Screenshot after adding product
        ScreenshotUtil.capture(driver, "ProductAdded");

        pause();
    }

    public void openCart() {

        driver.findElement(cartIcon).click();

        ScreenshotUtil.capture(driver, "CartOpened");

        pause();
    }

    private void pause() {
        try {
            Thread.sleep(500); // execution delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}