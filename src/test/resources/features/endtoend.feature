@endtoend
Feature: Compra end to end en Automation Exercise

  Como usuario registrado de Automation Exercise
  Quiero iniciar sesión, agregar productos al carrito y completar el pago
  Para validar el flujo completo de compra

  Background:
    Given el usuario navega a la página principal
    And accede a la opción Signup Login

  @purchase_e2e
  Scenario Outline: Compra exitosa de varios productos
    When inicia sesión con email "<emailAddress>" y contraseña "<password>"
    Then debe visualizar que inició sesión correctamente como "<userName>"
    When accede a la página de productos
    And agrega los productos "<productOne>", "<productTwo>" y "<productThree>" al carrito
    And accede al carrito de compras desde la confirmación
    Then debe visualizar los productos "<productOne>", "<productTwo>" y "<productThree>" en el carrito
    When procede con el checkout
    And ingresa el comentario de la orden "<orderComment>"
    And realiza el pedido
    And completa el pago con nombre "<cardName>", número "<cardNumber>", cvc "<cvc>", mes "<expirationMonth>" y año "<expirationYear>"
    Then debe visualizar el mensaje de orden realizada "<orderMessage>"
    When continúa después de realizar la orden
    And cierra sesión
    Then debe visualizar la opción Signup Login

    Examples:
      | emailAddress              | password   | userName   | productOne | productTwo | productThree     | orderComment      | cardName   | cardNumber    | cvc | expirationMonth | expirationYear | orderMessage  |
      | walterflores056@gmail.com | Prueba123. | Walter     | Blue Top   | Men Tshirt | Sleeveless Dress | URGENTE POR FAVOR | Walter     | 1234567891234 | 311 | 12              | 2030           | ORDER PLACED! |