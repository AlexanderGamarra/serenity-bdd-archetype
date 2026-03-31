package pages;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;


public class CartPage extends PageObject {

    public void verifyTotalPrice(int total_price){
        $(By.xpath("//h3[contains(text(),'"+total_price+"')]")).isVisible();
    }

    public void selectPlaceOrderButton(){
        $(By.xpath("//button[contains(text(),'Place Order')]")).waitUntilVisible().click();

    }


}