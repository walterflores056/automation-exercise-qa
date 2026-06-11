package com.automationexercise.questions;

import com.automationexercise.pages.LoginPage;

public class LoginQuestions {

    private final LoginPage loginPage;

    public LoginQuestions() {
        this.loginPage = new LoginPage();
    }

    public String loggedUserText() {
        return loginPage.getLoggedUserText();
    }

    public String loginErrorMessage() {
        return loginPage.getLoginErrorMessage();
    }
}