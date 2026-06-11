package com.automationexercise.pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private final By commentTextArea = By.name("message");
    private final By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");

    public void enterOrderComment(String comment) {
        scrollToElement(commentTextArea);
        type(commentTextArea, comment);
    }

    public void placeOrder() {
        scrollToElement(placeOrderButton);
        click(placeOrderButton);
    }
}