package com.automationexercise.actions;

import com.automationexercise.pages.LoginPage;

public class LoginActions {

    private final LoginPage loginPage;

    public LoginActions() {
        this.loginPage = new LoginPage();
    }

    public void loginWithCredentials(String email, String password) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
    }
}