package com.automationexercise.actions;

import com.automationexercise.pages.PaymentPage;

public class PaymentActions {

    private final PaymentPage paymentPage;

    public PaymentActions() {
        this.paymentPage = new PaymentPage();
    }

    public void completePayment(String cardName, String cardNumber, String cvc, String expirationMonth, String expirationYear) {
        paymentPage.enterPaymentInformation(cardName, cardNumber, cvc, expirationMonth, expirationYear);
        paymentPage.payAndConfirmOrder();
    }
}