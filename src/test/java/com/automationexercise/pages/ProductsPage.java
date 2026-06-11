package com.automationexercise.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private final By productsTitle = By.xpath("//h2[contains(text(),'All Products')]");
    private final By cartModal = By.id("cartModal");
    private final By continueShoppingButton = By.xpath("//button[normalize-space()='Continue Shopping']");
    private final By viewCartButton = By.xpath("//u[normalize-space()='View Cart']/ancestor::a");

    public boolean isProductsPageDisplayed() {
        return isVisible(productsTitle);
    }

    public void addProductToCart(String productName) {
        By productContainer = By.xpath(
                "//p[normalize-space()='" + productName + "']/ancestor::div[contains(@class,'product-image-wrapper')]"
        );

        By addToCartButton = By.xpath(
                "//p[normalize-space()='" + productName + "']/ancestor::div[contains(@class,'product-image-wrapper')]//a[contains(@class,'add-to-cart')]"
        );

        scrollToElement(productContainer);
        click(addToCartButton);
        waitForCartModal();
    }

    public void continueShopping() {
        waitForCartModal();
        click(continueShoppingButton);
    }

    public void goToCartFromConfirmation() {
        waitForCartModal();
        click(viewCartButton);
    }

    private void waitForCartModal() {
        waitForVisibility(cartModal);
    }
}