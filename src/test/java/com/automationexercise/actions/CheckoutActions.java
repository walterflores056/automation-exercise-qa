package com.automationexercise.actions;

import com.automationexercise.pages.CartPage;
import com.automationexercise.pages.CheckoutPage;

public class CheckoutActions {

    private final CartPage cartPage;
    private final CheckoutPage checkoutPage;

    public CheckoutActions() {
        this.cartPage = new CartPage();
        this.checkoutPage = new CheckoutPage();
    }

    public void proceedToCheckout() {
        cartPage.proceedToCheckout();
    }

    public void enterOrderComment(String comment) {
        checkoutPage.enterOrderComment(comment);
    }

    public void placeOrder() {
        checkoutPage.placeOrder();
    }
}