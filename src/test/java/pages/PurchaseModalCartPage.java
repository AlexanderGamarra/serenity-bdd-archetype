package pages;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class PurchaseModalCartPage extends PageObject {

    @FindBy(xpath = "//h5[contains(text(),'Place order')]")
    private WebElementFacade title;

    @FindBy(id = "name")
    private WebElementFacade nameField;

    @FindBy(id = "country")
    private WebElementFacade countryField;

    @FindBy(id = "city")
    private WebElementFacade cityField;

    @FindBy(id = "card")
    private WebElementFacade creditCardField;

    @FindBy(id = "month")
    private WebElementFacade monthField;

    @FindBy(id = "year")
    private WebElementFacade yearField;

    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElementFacade purchaseButton;

    public void fillOrderDetails(int total_price,String name, String country, String city, String card, String month, String year) {
        element(title).waitUntilVisible();
        $("//label[contains(text(),'Total: "+total_price+"')]").isVisible();

        nameField.type(name);
        countryField.type(country);
        cityField.type(city);
        creditCardField.type(card);
        monthField.type(month);
        yearField.type(year);
    }

    public void clickPurchase() {
        purchaseButton.click();
    }
}
