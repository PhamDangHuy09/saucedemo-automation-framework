package Actions;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ui.CartPageUI;

import java.util.ArrayList;
import java.util.List;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // =========================
    // PAGE INFORMATION
    // =========================

    public String getPageTitle() {
        return driver.findElement(
                CartPageUI.PAGE_TITLE).getText();
    }

    public String getQuantityLabel() {
        return driver.findElement(
                CartPageUI.QUANTITY_LABEL).getText();
    }

    public String getDescriptionLabel() {
        return driver.findElement(
                CartPageUI.DESCRIPTION_LABEL).getText();
    }

    // =========================
    // PRODUCT INFORMATION
    // =========================

    public int getTotalCartItem() {
        return driver.findElements(
                CartPageUI.CART_ITEMS).size();
    }

    public String getProductName() {
        return driver.findElement(
                CartPageUI.ITEM_NAME).getText();
    }

    public String getProductDescription() {
        return driver.findElement(
                CartPageUI.ITEM_DESCRIPTION).getText();
    }

    public String getProductPrice() {
        return driver.findElement(
                CartPageUI.ITEM_PRICE).getText();
    }

    public String getQuantity() {
        return driver.findElement(
                CartPageUI.ITEM_QUANTITY).getText();
    }

    public List<String> getAllProductNames() {

        List<String> productNames =
                new ArrayList<>();

        List<WebElement> products =
                driver.findElements(
                        CartPageUI.ITEM_NAME);

        for (WebElement product : products) {
            productNames.add(product.getText());
        }

        return productNames;
    }

    public List<String> getAllProductPrices() {

        List<String> productPrices =
                new ArrayList<>();

        List<WebElement> prices =
                driver.findElements(
                        CartPageUI.ITEM_PRICE);

        for (WebElement price : prices) {
            productPrices.add(price.getText());
        }

        return productPrices;
    }

    // =========================
    // BUTTONS
    // =========================

    public boolean isCheckoutButtonDisplayed() {
        return driver.findElement(
                        CartPageUI.CHECKOUT_BUTTON)
                .isDisplayed();
    }

    public boolean isContinueShoppingDisplayed() {
        return driver.findElement(
                        CartPageUI.CONTINUE_SHOPPING_BUTTON)
                .isDisplayed();
    }

    public boolean isRemoveButtonDisplayed() {
        return driver.findElement(
                        CartPageUI.REMOVE_BUTTON)
                .isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(
                        CartPageUI.CHECKOUT_BUTTON)
                .click();
    }

    public void clickContinueShopping() {
        driver.findElement(
                        CartPageUI.CONTINUE_SHOPPING_BUTTON)
                .click();
    }

    public void clickRemove() {
        driver.findElement(
                        CartPageUI.REMOVE_BUTTON)
                .click();
    }

    public void removeAllProducts() {

        List<WebElement> removeButtons =
                driver.findElements(
                        CartPageUI.ALL_REMOVE_BUTTONS);

        while (!removeButtons.isEmpty()) {

            removeButtons.get(0).click();

            removeButtons =
                    driver.findElements(
                            CartPageUI.ALL_REMOVE_BUTTONS);
        }
    }

    // =========================
    // CART BADGE
    // =========================

    public String getCartBadgeCount() {

        try {
            return driver.findElement(
                            CartPageUI.CART_BADGE)
                    .getText();
        }
        catch (NoSuchElementException e) {
            return "0";
        }
    }

    public boolean isCartBadgeDisplayed() {

        try {
            return driver.findElement(
                            CartPageUI.CART_BADGE)
                    .isDisplayed();
        }
        catch (Exception e) {
            return false;
        }
    }

    // =========================
    // VALIDATION
    // =========================

    public boolean isCartEmpty() {
        return getTotalCartItem() == 0;
    }

    public boolean isProductDisplayed(String productName) {

        List<String> products =
                getAllProductNames();

        return products.contains(productName);
    }
}