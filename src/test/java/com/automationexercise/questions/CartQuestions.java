package com.automationexercise.questions;

import com.automationexercise.pages.CartPage;

import java.util.List;

public class CartQuestions {

    private final CartPage cartPage;

    public CartQuestions() {
        this.cartPage = new CartPage();
    }

    public boolean areProductsVisible(List<String> productNames) {
        return productNames.stream()
                .allMatch(cartPage::isProductDisplayedInCart);
    }
}