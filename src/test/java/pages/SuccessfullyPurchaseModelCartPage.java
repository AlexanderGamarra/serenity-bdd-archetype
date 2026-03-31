package pages;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class SuccessfullyPurchaseModelCartPage extends PageObject {

    @FindBy(xpath = "//h2[contains(text(),'Thank you for your purchase!')]")
    public WebElementFacade title;

    @FindBy(xpath = "//p[@class='lead text-muted ']")
    public WebElementFacade description;

    @FindBy(xpath = "//button[@class='confirm btn btn-lg btn-primary']")
    public WebElementFacade OkButton;

    public void verifySuccessfullyPurchase() {
        title.isVisible();
    }
    public void verifyInfo() {
        description.waitUntilVisible().getText();
    }
    public void confirmPurchase() {
        OkButton.click();
    }
}
