package com.automationexercise.pages;

import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private final By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    public boolean isProductDisplayedInCart(String productName) {
        By productInCart = By.xpath("//td[contains(@class,'cart_description')]//a[normalize-space()='" + productName + "']");
        return isVisible(productInCart);
    }

    public void proceedToCheckout() {
        scrollToElement(proceedToCheckoutButton);
        click(proceedToCheckoutButton);
    }
}