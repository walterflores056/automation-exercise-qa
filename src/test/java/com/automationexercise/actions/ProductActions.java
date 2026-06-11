package com.automationexercise.actions;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.ProductsPage;

import java.util.List;

public class ProductActions {

    private final HomePage homePage;
    private final ProductsPage productsPage;

    public ProductActions() {
        this.homePage = new HomePage();
        this.productsPage = new ProductsPage();
    }

    public void goToProductsPage() {
        homePage.goToProducts();
    }

    public void addProductsToCart(List<String> productNames) {
        for (int i = 0; i < productNames.size(); i++) {
            productsPage.addProductToCart(productNames.get(i));

            boolean isLastProduct = i == productNames.size() - 1;

            if (!isLastProduct) {
                productsPage.continueShopping();
            }
        }
    }

    public void goToCartFromConfirmation() {
        productsPage.goToCartFromConfirmation();
    }
}