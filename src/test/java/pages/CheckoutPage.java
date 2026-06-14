package pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {

    private Page page;

    private static final String FIRST_NAME_FIELD = "#first-name";
    private static final String LAST_NAME_FIELD = "#last-name";
    private static final String POSTAL_CODE_FIELD = "#postal-code";
    private static final String CONTINUE_BUTTON = "#continue";
    private static final String FINISH_BUTTON = ".btn.btn_action.btn_medium.cart_button";

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void fillForm() {
        page.locator(FIRST_NAME_FIELD).fill("fernando");
        page.locator(LAST_NAME_FIELD).fill("QA");
        page.locator(POSTAL_CODE_FIELD).fill("12345");
    }

    public void finish() {
        page.locator(CONTINUE_BUTTON).click();
        page.locator(FINISH_BUTTON).click();    }

    public boolean isSuccess() {
        return page.locator(".title").isVisible();
    }
}