package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.*;

public class CheckoutSteps {

    LoginPage login = new LoginPage(Hooks.page);
    ProductsPage products = new ProductsPage(Hooks.page);
    CartPage cart = new CartPage(Hooks.page);
    CheckoutPage checkout = new CheckoutPage(Hooks.page);

    @Given("usuario con producto en carrito")
    public void setup() {
        login.goTo();
        login.login("standard_user", "secret_sauce");
        products.addProduct();
        products.goToCart();
    }

    @When("completa el checkout")
    public void checkout() {
        cart.checkout();
        checkout.fillForm();
        checkout.finish();
    }

    @Then("valida compra exitosa")
    public void validate() {
        Assert.assertTrue(checkout.isSuccess());
    }
}