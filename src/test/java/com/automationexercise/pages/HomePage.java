package com.automationexercise.pages;

import com.automationexercise.utils.Constants;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By signupLoginOption = By.xpath("//a[contains(text(),'Signup / Login')]");
    private final By productsOption = By.xpath("//a[contains(text(),'Products')]");
    private final By logoutOption = By.xpath("//a[contains(text(),'Logout')]");

    public void openHomePage() {
        openUrl(Constants.BASE_URL);
    }

    public void goToSignupLogin() {
        click(signupLoginOption);
    }

    public void goToProducts() {
        click(productsOption);
    }

    public void logout() {
        click(logoutOption);
    }

    public boolean isSignupLoginOptionDisplayed() {
        return isVisible(signupLoginOption);
    }
}