package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.HomePage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.CheckoutCompletePage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        Thread.sleep(2000);

        HomePage home = new HomePage(driver);
        home.addProductToCart();
        home.openCart();

        Thread.sleep(2000);

        CartPage cart = new CartPage(driver);
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.enterDetails("John", "Tester", "600001");

        checkout.continueCheckout();
        checkout.finishOrder();

        CheckoutCompletePage complete =
                new CheckoutCompletePage(driver);

        Assert.assertEquals(
                complete.getSuccessMessage(),
                "Thank you for your order!");
    }
}
