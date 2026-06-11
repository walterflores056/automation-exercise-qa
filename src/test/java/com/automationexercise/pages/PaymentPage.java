package com.automationexercise.pages;

import org.openqa.selenium.By;

public class PaymentPage extends BasePage {

    private final By nameOnCardInput = By.name("name_on_card");
    private final By cardNumberInput = By.name("card_number");
    private final By cvcInput = By.name("cvc");
    private final By expirationMonthInput = By.name("expiry_month");
    private final By expirationYearInput = By.name("expiry_year");
    private final By payAndConfirmOrderButton = By.id("submit");

    public void enterPaymentInformation(String cardName, String cardNumber, String cvc, String expirationMonth, String expirationYear) {
        type(nameOnCardInput, cardName);
        type(cardNumberInput, cardNumber);
        type(cvcInput, cvc);
        type(expirationMonthInput, expirationMonth);
        type(expirationYearInput, expirationYear);
    }

    public void payAndConfirmOrder() {
        scrollToElement(payAndConfirmOrderButton);
        click(payAndConfirmOrderButton);
    }
}