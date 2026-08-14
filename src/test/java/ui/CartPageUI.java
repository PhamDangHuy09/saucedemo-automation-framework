package ui;

import org.openqa.selenium.By;

public class CartPageUI {

    // Header
    public static final By PAGE_TITLE =
            By.className("title");

    // Columns
    public static final By QUANTITY_LABEL =
            By.className("cart_quantity_label");

    public static final By DESCRIPTION_LABEL =
            By.className("cart_desc_label");

    // Product Information
    public static final By CART_ITEMS =
            By.className("cart_item");

    public static final By ITEM_NAME =
            By.className("inventory_item_name");

    public static final By ITEM_DESCRIPTION =
            By.className("inventory_item_desc");

    public static final By ITEM_PRICE =
            By.className("inventory_item_price");

    public static final By ITEM_QUANTITY =
            By.className("cart_quantity");

    // Buttons
    public static final By CHECKOUT_BUTTON =
            By.id("checkout");

    public static final By CONTINUE_SHOPPING_BUTTON =
            By.id("continue-shopping");

    public static final By REMOVE_BUTTON =
            By.xpath("//button[contains(text(),'Remove')]");

    public static final By ALL_REMOVE_BUTTONS =
            By.xpath("//button[contains(text(),'Remove')]");

    // Cart Badge
    public static final By CART_BADGE =
            By.className("shopping_cart_badge");
}