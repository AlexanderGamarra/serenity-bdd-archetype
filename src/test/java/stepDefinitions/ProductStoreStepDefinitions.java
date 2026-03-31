package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import pages.*;
import utils.util;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductStoreStepDefinitions {

    HomePage homePage;
    ProductDetailPage productDetailPage;
    CartPage cartPage;
    PurchaseModalCartPage purchaseModalCartPage;
    SuccessfullyPurchaseModelCartPage successfullyPurchaseModelCartPage;

    @Given("User enters to the product store")
    public void navigateToHome() {homePage.open();}

    @When("User adds the following products to the cart")
    public void addProductsToCart(List<Map<String, String>> products) {
        int total_price = 0;
        for (Map<String, String> product : products) {
            String category = product.get("category");
            String product_name = product.get("product");

            homePage.selectCategory(category);
            homePage.selectProduct(product_name);
            total_price = total_price + productDetailPage.verifyProduct(product_name);
            productDetailPage.addToCart();
            productDetailPage.acceptAlert();
            productDetailPage.goToHome();
        }
        Serenity.setSessionVariable("TotalPrice").to(total_price);

    }

    @Then("User go to the cart")
    public void userGoToTheCart() {
        homePage.goToCart();
    }

    @And("User verifies the listed products")
    public void userVerifiesTheListedProducts() {
        cartPage.verifyTotalPrice(Serenity.sessionVariableCalled("TotalPrice"));
    }

    @And("User complete the purchase information")
    public void userCompleteThePurchaseInformation(List<Map<String, String>> purchase_information) {
        cartPage.selectPlaceOrderButton();
        for (Map<String, String> info : purchase_information) {
            String credit_card = info.get("Credit Card");
            String name = info.get("Name");
            Serenity.setSessionVariable("CardNumber").to(credit_card);
            Serenity.setSessionVariable("Name").to(name);
            purchaseModalCartPage.fillOrderDetails(
                    Serenity.sessionVariableCalled("TotalPrice"), name , info.get("Country"),
                    info.get("City"), credit_card, info.get("Month"), info.get("Year"));
            break;
        }
    }

    @When("User buys the products")
    public void userBuysTheProducts() {
        purchaseModalCartPage.clickPurchase();
    }

    @Then("User verifies the successful purchase")
    public void userVerifiesTheSuccessfulPurchase() {

        String name = "Name: " + Serenity.sessionVariableCalled("Name");
        String card_number = "Card Number: " + Serenity.sessionVariableCalled("CardNumber");
        String amount = "Amount: "+Serenity.sessionVariableCalled("TotalPrice")+" USD";
        String date = "Date: " + util.getFormatterDate();

        successfullyPurchaseModelCartPage.verifySuccessfullyPurchase();
        successfullyPurchaseModelCartPage.verifyInfo();
        assertTrue(successfullyPurchaseModelCartPage.description.getText().contains("Id:"));
        assertTrue(successfullyPurchaseModelCartPage.description.getText().contains(amount));
        assertTrue(successfullyPurchaseModelCartPage.description.getText().contains(card_number));
        assertTrue(successfullyPurchaseModelCartPage.description.getText().contains(name));
        //assertTrue(successfullyPurchaseModelCartPage.description.getText().contains(date));
        successfullyPurchaseModelCartPage.confirmPurchase();
    }
}
