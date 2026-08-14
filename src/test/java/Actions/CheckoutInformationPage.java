package Actions;

import org.openqa.selenium.WebDriver;
import ui.CheckoutInformationPageUI;

public class CheckoutInformationPage {

    WebDriver driver;

    public CheckoutInformationPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterFirstName(String firstName){
        driver.findElement(
                        CheckoutInformationPageUI.FIRST_NAME)
                .sendKeys(firstName);
    }

    public void enterLastName(String lastName){
        driver.findElement(
                        CheckoutInformationPageUI.LAST_NAME)
                .sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode){
        driver.findElement(
                        CheckoutInformationPageUI.POSTAL_CODE)
                .sendKeys(postalCode);
    }

    public void clickContinue(){
        driver.findElement(
                        CheckoutInformationPageUI.CONTINUE_BUTTON)
                .click();
    }
}