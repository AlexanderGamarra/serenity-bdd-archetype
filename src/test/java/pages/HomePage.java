package pages;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {
    public void selectCategory(String category) {

        int element;

        switch (category.toUpperCase()){
            case "PHONES":
                element = 1;
                break;
            case "LAPTOPS":
                element = 2;
                break;
            case "MONITORS":
                element = 3;
                break;
            default:
                element = 0;
        }

        $(By.xpath("//*[@id=\"itemc\"]["+element+"]")).waitUntilVisible().click();
    }

    public void selectProduct(String product){
        $(By.xpath("//a[contains(text(),'"+ product +"')]")).waitUntilVisible().click();
    }

    public void goToCart(){
        $(By.id("cartur")).click();
    }
}