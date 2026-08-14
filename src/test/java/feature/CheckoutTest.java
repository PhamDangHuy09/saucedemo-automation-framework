package feature;

import Actions.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import untils.Hook;

public class CheckoutTest extends Hook {

    CheckoutInformationPage checkoutPage;

    @BeforeMethod
    public void prepareCheckout(){

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        InventoryPage inventoryPage =
                new InventoryPage(driver);

        inventoryPage.addBackpackToCart();
        inventoryPage.clickCart();

        CartPage cartPage =
                new CartPage(driver);

        cartPage.clickCheckout();

        checkoutPage =
                new CheckoutInformationPage(driver);
    }

    @Test
    public void verifyCheckoutSuccessfully(){

        checkoutPage.enterFirstName("Huy");
        checkoutPage.enterLastName("Pham");
        checkoutPage.enterPostalCode("700000");

        checkoutPage.clickContinue();
        System.out.println(driver.getCurrentUrl());
        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("checkout-step-two"));
    }
}