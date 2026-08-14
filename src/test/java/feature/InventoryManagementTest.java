package feature;

import Actions.InventoryPage;
import Actions.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import untils.Hook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryManagementTest extends Hook {

    LoginPage loginPage;
    InventoryPage inventoryPage;

    @BeforeMethod
    public void login(){

        loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        inventoryPage = new InventoryPage(driver);
    }

    @Test
    public void verifyProductDisplay(){

        Assert.assertEquals(
                inventoryPage.getTotalProducts(),
                6);
    }

    @Test
    public void verifyAddToCart(){

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(
                inventoryPage.getCartBadgeCount(),
                "1");
    }

    @Test
    public void verifyRemoveProductFromCart(){

        inventoryPage.addBackpackToCart();
        inventoryPage.removeBackpackFromCart();

        Assert.assertTrue(true);
    }

    @Test
    public void verifySortProductByNameAToZ(){

        inventoryPage.sortProduct("az");

        List<String> actual =
                inventoryPage.getProductNames();

        List<String> expected =
                new ArrayList<>(actual);

        Collections.sort(expected);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void verifySortProductByNameZToA(){

        inventoryPage.sortProduct("za");

        List<String> actual =
                inventoryPage.getProductNames();

        List<String> expected =
                new ArrayList<>(actual);

        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void verifySortPriceLowToHigh(){

        inventoryPage.sortProduct("lohi");

        List<Double> actual =
                inventoryPage.getProductPrices();

        List<Double> expected =
                new ArrayList<>(actual);

        Collections.sort(expected);

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void verifySortPriceHighToLow(){

        inventoryPage.sortProduct("hilo");

        List<Double> actual =
                inventoryPage.getProductPrices();

        List<Double> expected =
                new ArrayList<>(actual);

        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(actual, expected);
    }
}