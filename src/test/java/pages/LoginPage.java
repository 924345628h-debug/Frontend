package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    private static final String USERNAME_FIELD = "#user-name";
    private static final String PASSWORD_FIELD = "#password";
    private static final String LOGIN_BUTTON = "#login-button";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void goTo() {
        page.navigate("https://www.saucedemo.com/");
    }

    public void login(String user, String pass) {
        page.locator(USERNAME_FIELD).fill(user);
        page.locator(PASSWORD_FIELD).fill(pass);
        page.locator(LOGIN_BUTTON).click();
    }

    public boolean isErrorVisible() {
        return page.locator("[data-test='error']").isVisible();
    }
}