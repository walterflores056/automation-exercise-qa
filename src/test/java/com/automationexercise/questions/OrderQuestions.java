package com.automationexercise.questions;

import com.automationexercise.pages.HomePage;
import com.automationexercise.pages.OrderPlacedPage;

public class OrderQuestions {

    private final OrderPlacedPage orderPlacedPage;
    private final HomePage homePage;

    public OrderQuestions() {
        this.orderPlacedPage = new OrderPlacedPage();
        this.homePage = new HomePage();
    }

    public String orderPlacedMessage() {
        return orderPlacedPage.getOrderPlacedMessage();
    }

    public boolean isSignupLoginOptionVisible() {
        return homePage.isSignupLoginOptionDisplayed();
    }
}