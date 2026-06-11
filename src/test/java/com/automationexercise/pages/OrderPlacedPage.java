package com.automationexercise.pages;

import org.openqa.selenium.By;

public class OrderPlacedPage extends BasePage {

    private final By orderPlacedMessage = By.xpath("//b[normalize-space()='Order Placed!']");
    private final By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public String getOrderPlacedMessage() {
        return getText(orderPlacedMessage).toUpperCase();
    }

    public void continueAfterOrder() {
        click(continueButton);
    }
}