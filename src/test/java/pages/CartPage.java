package pages;

import com.microsoft.playwright.Page;

public class CartPage {

    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public boolean hasProducts() {
        return page.locator(".cart_item").count() > 0;
    }

    public void checkout() {
        page.click("#checkout");
    }
}