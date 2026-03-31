package pages;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailPage extends PageObject {
    public int verifyProduct(String product) {
        $(By.xpath("//h2[contains(text(),'"+product+"')]")).isVisible();
        String rawText = $(".price-container").getText();
        String price = rawText.replaceAll("[^0-9]", "");
        return Integer.parseInt(price);
    }

    public void addToCart(){
        $(By.xpath("//a[contains(text(),'Add to cart')]")).click();
    }

    public void acceptAlert() {
        waitFor(ExpectedConditions.alertIsPresent());
        getDriver().switchTo().alert().accept();
    }

    public void goToHome(){
        $(By.xpath("//a[contains(text(),'PRODUCT STORE')]")).click();
    }
}