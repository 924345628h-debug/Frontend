package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.*;

public class CartSteps {

    LoginPage login = new LoginPage(Hooks.page);
    ProductsPage products = new ProductsPage(Hooks.page);
    CartPage cart = new CartPage(Hooks.page);

    @Given("usuario logueado")
    public void loggedUser() {
        login.goTo();
        login.login("standard_user", "secret_sauce");
    }

    @When("agrega producto al carrito")
    public void addProduct() {
        products.getPage().locator("#add-to-cart-sauce-labs-backpack").click();
        products.goToCart();
    }

    @Then("valida producto en carrito")
    public void validateCart() {
        Assert.assertTrue(cart.hasProducts());
    }
}