package Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import ui.InventoryPageUI;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public void addBackpackToCart(){
        driver.findElement(
                        InventoryPageUI.ADD_BACKPACK_BUTTON)
                .click();
    }

    public void removeBackpackFromCart(){
        driver.findElement(
                        InventoryPageUI.REMOVE_BACKPACK_BUTTON)
                .click();
    }

    public String getCartBadgeCount(){
        return driver.findElement(
                        InventoryPageUI.SHOPPING_CART_BADGE)
                .getText();
    }

    public void clickCart(){
        driver.findElement(
                        InventoryPageUI.SHOPPING_CART_LINK)
                .click();
    }

    public int getTotalProducts(){
        return driver.findElements(
                        InventoryPageUI.PRODUCT_LIST)
                .size();
    }

    public void sortProduct(String value){
        Select select = new Select(
                driver.findElement(
                        InventoryPageUI.SORT_DROPDOWN));

        select.selectByValue(value);
    }

    public List<String> getProductNames(){

        List<String> names = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(
                        InventoryPageUI.PRODUCT_NAMES);

        for(WebElement e : elements){
            names.add(e.getText());
        }

        return names;
    }

    public List<Double> getProductPrices(){

        List<Double> prices = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(
                        InventoryPageUI.PRODUCT_PRICES);

        for(WebElement e : elements){

            String price =
                    e.getText().replace("$","");

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }
}
