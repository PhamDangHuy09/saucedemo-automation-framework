package ui;

import org.openqa.selenium.By;

public class InventoryPageUI {

    public static final By PRODUCT_LIST = By.className("inventory_item");

    public static final By SHOPPING_CART_BADGE =
            By.className("shopping_cart_badge");

    public static final By SHOPPING_CART_LINK =
            By.className("shopping_cart_link");

    public static final By SORT_DROPDOWN =
            By.className("product_sort_container");

    public static final By PRODUCT_NAMES =
            By.className("inventory_item_name");

    public static final By PRODUCT_PRICES =
            By.className("inventory_item_price");

    public static final By ADD_BACKPACK_BUTTON =
            By.id("add-to-cart-sauce-labs-backpack");

    public static final By REMOVE_BACKPACK_BUTTON =
            By.id("remove-sauce-labs-backpack");
}
