package pages;

import com.microsoft.playwright.Page;

public class ProductsPage {

    private Page page;

    public ProductsPage(Page page) {
        this.page = page;
    }

    public void addProduct() {
        page.click(".inventory_item button");
    }
    public Page getPage() {
        return page;
    }

    public void goToCart() {
        page.click(".shopping_cart_link");
    }

    public boolean isLoaded() {
        return page.locator(".inventory_list").isVisible();
    }
}