package feature;

import Actions.CartPage;
import Actions.InventoryPage;
import Actions.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import untils.Hook;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartTest extends Hook {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @BeforeMethod
    public void setupCartPage() {

        loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));

        inventoryPage = new InventoryPage(driver);

        inventoryPage.addBackpackToCart();

        inventoryPage.clickCart();

        cartPage = new CartPage(driver);
    }

    @Test(priority = 1)
    public void verifyCartPageTitle() {

        Assert.assertTrue(
                driver.getPageSource().contains("Your Cart"),
                "Your Cart title is not displayed");
    }

    @Test(priority = 2)
    public void verifyCheckoutButtonDisplayed() {

        Assert.assertTrue(
                cartPage.isCheckoutButtonDisplayed(),
                "Checkout button is not displayed");
    }

    @Test(priority = 3)
    public void verifyContinueShoppingButtonDisplayed() {

        Assert.assertTrue(
                cartPage.isContinueShoppingDisplayed(),
                "Continue Shopping button is not displayed");
    }

    @Test(priority = 4)
    public void verifyRemoveButtonDisplayed() {

        Assert.assertTrue(
                cartPage.isRemoveButtonDisplayed(),
                "Remove button is not displayed");
    }

    @Test(priority = 5)
    public void verifyCartItemCount() {

        Assert.assertEquals(
                cartPage.getTotalCartItem(),
                1,
                "Incorrect cart item count");
    }

    @Test(priority = 6)
    public void verifyProductNameDisplayedCorrectly() {

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack",
                "Incorrect product name");
    }

    @Test(priority = 7)
    public void verifyProductPriceDisplayedCorrectly() {

        Assert.assertEquals(
                cartPage.getProductPrice(),
                "$29.99",
                "Incorrect product price");
    }

    @Test(priority = 8)
    public void verifyProductQuantityDisplayedCorrectly() {

        Assert.assertEquals(
                cartPage.getQuantity(),
                "1",
                "Incorrect product quantity");
    }

    @Test(priority = 9)
    public void verifyRemoveProductFromCart() {

        cartPage.clickRemove();

        Assert.assertEquals(
                cartPage.getTotalCartItem(),
                0,
                "Product is not removed");
    }

    @Test(priority = 10)
    public void verifyCartEmptyAfterRemoveProduct() {

        cartPage.clickRemove();

        Assert.assertTrue(
                cartPage.getTotalCartItem() == 0,
                "Cart is not empty");
    }

    @Test(priority = 11)
    public void verifyContinueShoppingNavigation() {

        cartPage.clickContinueShopping();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Navigation to inventory failed");
    }

    @Test(priority = 12)
    public void verifyCheckoutNavigation() {

        cartPage.clickCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one"),
                "Navigation to checkout page failed");
    }

    @Test(priority = 13)
    public void verifyCartBadgeEqualItemCount() {

        String cartItemCount =
                String.valueOf(cartPage.getTotalCartItem());

        cartPage.clickContinueShopping();

        String badgeCount =
                inventoryPage.getCartBadgeCount();

        Assert.assertEquals(
                badgeCount,
                cartItemCount,
                "Badge count does not match cart item count");
    }

    @Test(priority = 14)
    public void verifyCartDataAfterRefresh() {

        driver.navigate().refresh();

        Assert.assertEquals(
                cartPage.getTotalCartItem(),
                1,
                "Cart data lost after refresh");
    }

    @Test(priority = 15)
    public void verifyProductStillDisplayedAfterRefresh() {

        driver.navigate().refresh();

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack");
    }

    @Test(priority = 16)
    public void verifyCheckoutButtonAfterRefresh() {

        driver.navigate().refresh();

        Assert.assertTrue(
                cartPage.isCheckoutButtonDisplayed());
    }

    @Test(priority = 17)
    public void verifyContinueShoppingButtonAfterRefresh() {

        driver.navigate().refresh();

        Assert.assertTrue(
                cartPage.isContinueShoppingDisplayed());
    }

    @Test(priority = 18)
    public void verifyBrowserBackFromCart() {

        driver.navigate().back();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"));
    }

    @Test(priority = 19)
    public void verifyBrowserForwardToCart() {

        driver.navigate().back();

        driver.navigate().forward();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart"));
    }

    @Test(priority = 20)
    public void verifyRemoveButtonDisappearAfterRemoveProduct() {

        cartPage.clickRemove();

        Assert.assertEquals(
                cartPage.getTotalCartItem(),
                0);
    }

}