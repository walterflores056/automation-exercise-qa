package com.automationexercise.stepdefinitions;

import com.automationexercise.actions.CheckoutActions;
import com.automationexercise.actions.OrderActions;
import com.automationexercise.actions.PaymentActions;
import com.automationexercise.actions.ProductActions;
import com.automationexercise.questions.CartQuestions;
import com.automationexercise.questions.OrderQuestions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ProductStepDefinitions {

    private final ProductActions productActions;
    private final CheckoutActions checkoutActions;
    private final PaymentActions paymentActions;
    private final OrderActions orderActions;
    private final CartQuestions cartQuestions;
    private final OrderQuestions orderQuestions;

    public ProductStepDefinitions() {
        this.productActions = new ProductActions();
        this.checkoutActions = new CheckoutActions();
        this.paymentActions = new PaymentActions();
        this.orderActions = new OrderActions();
        this.cartQuestions = new CartQuestions();
        this.orderQuestions = new OrderQuestions();
    }

    @When("accede a la página de productos")
    public void accedeALaPaginaDeProductos() {
        productActions.goToProductsPage();
    }

    @When("agrega los productos {string}, {string} y {string} al carrito")
    public void agregaLosProductosAlCarrito(String productOne, String productTwo, String productThree) {
        productActions.addProductsToCart(List.of(productOne, productTwo, productThree));
    }

    @When("accede al carrito de compras desde la confirmación")
    public void accedeAlCarritoDeComprasDesdeLaConfirmacion() {
        productActions.goToCartFromConfirmation();
    }

    @Then("debe visualizar los productos {string}, {string} y {string} en el carrito")
    public void debeVisualizarLosProductosEnElCarrito(String productOne, String productTwo, String productThree) {
        List<String> expectedProducts = List.of(productOne, productTwo, productThree);

        assertTrue("No todos los productos se visualizan en el carrito: " + expectedProducts,
                cartQuestions.areProductsVisible(expectedProducts));
    }

    @When("procede con el checkout")
    public void procedeConElCheckout() {
        checkoutActions.proceedToCheckout();
    }

    @When("ingresa el comentario de la orden {string}")
    public void ingresaElComentarioDeLaOrden(String orderComment) {
        checkoutActions.enterOrderComment(orderComment);
    }

    @When("realiza el pedido")
    public void realizaElPedido() {
        checkoutActions.placeOrder();
    }

    @When("completa el pago con nombre {string}, número {string}, cvc {string}, mes {string} y año {string}")
    public void completaElPago(String cardName, String cardNumber, String cvc, String expirationMonth, String expirationYear) {
        paymentActions.completePayment(cardName, cardNumber, cvc, expirationMonth, expirationYear);
    }

    @Then("debe visualizar el mensaje de orden realizada {string}")
    public void debeVisualizarElMensajeDeOrdenRealizada(String expectedMessage) {
        assertEquals(expectedMessage, orderQuestions.orderPlacedMessage());
    }

    @When("continúa después de realizar la orden")
    public void continuaDespuesDeRealizarLaOrden() {
        orderActions.continueAfterOrder();
    }

    @When("cierra sesión")
    public void cierraSesion() {
        orderActions.logout();
    }

    @Then("debe visualizar la opción Signup Login")
    public void debeVisualizarLaOpcionSignupLogin() {
        assertTrue("No se visualiza la opción Signup / Login después del logout",
                orderQuestions.isSignupLoginOptionVisible());
    }
}