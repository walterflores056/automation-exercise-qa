package com.automationexercise.actions;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.OrderPlacedPage;

public class OrderActions {

    private final OrderPlacedPage orderPlacedPage;
    private final HomePage homePage;

    public OrderActions() {
        this.orderPlacedPage = new OrderPlacedPage();
        this.homePage = new HomePage();
    }

    public void continueAfterOrder() {
        orderPlacedPage.continueAfterOrder();
    }

    public void logout() {
        homePage.logout();
    }
}