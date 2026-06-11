package com.automationexercise.stepdefinitions;

import com.automationexercise.actions.LoginActions;
import com.automationexercise.pages.HomePage;
import com.automationexercise.questions.LoginQuestions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginStepDefinitions {

    private final HomePage homePage;
    private final LoginActions loginActions;
    private final LoginQuestions loginQuestions;

    public LoginStepDefinitions() {
        this.homePage = new HomePage();
        this.loginActions = new LoginActions();
        this.loginQuestions = new LoginQuestions();
    }

    @Given("el usuario navega a la página principal")
    public void elUsuarioNavegaALaPaginaPrincipal() {
        homePage.openHomePage();
    }

    @Given("accede a la opción Signup Login")
    public void accedeALaOpcionSignupLogin() {
        homePage.goToSignupLogin();
    }

    @When("inicia sesión con email {string} y contraseña {string}")
    public void iniciaSesionConEmailYContrasena(String emailAddress, String password) {
        loginActions.loginWithCredentials(emailAddress, password);
    }

    @Then("debe visualizar que inició sesión correctamente como {string}")
    public void debeVisualizarQueInicioSesionCorrectamenteComo(String userName) {
        String loggedUserText = loginQuestions.loggedUserText();
        assertTrue("El usuario logueado no se visualiza correctamente",
                loggedUserText.contains(userName));
    }

    @Then("debe visualizar el mensaje de error {string}")
    public void debeVisualizarElMensajeDeError(String expectedErrorMessage) {
        assertEquals(expectedErrorMessage, loginQuestions.loginErrorMessage());
    }
}