package com.automationexercise.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By emailInput = By.cssSelector("input[data-qa='login-email']");
    private final By passwordInput = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loggedUserText = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By loginErrorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public String getLoggedUserText() {
        return getText(loggedUserText);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }
}