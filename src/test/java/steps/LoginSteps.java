package steps;

import hooks.Hooks;
import io.cucumber.java.en.*;
import org.junit.Assert;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginSteps {

    LoginPage login = new LoginPage(Hooks.page);
    ProductsPage products = new ProductsPage(Hooks.page);

    @Given("el usuario abre la pagina")
    public void openPage() {
        login.goTo();
    }

    @When("inicia sesion con {string} y {string}")
    public void login(String user, String pass) {
        login.login(user, pass);
    }

    @Then("valida {string}")
    public void validate(String result) {
        if (result.equals("success")) {
            Assert.assertTrue(products.isLoaded());
        } else {
            Assert.assertTrue(login.isErrorVisible());
        }
    }
}