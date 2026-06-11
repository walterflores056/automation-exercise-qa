@products
Feature: Carrito de compras en Automation Exercise

  Como usuario de Automation Exercise
  Quiero agregar productos desde la página de productos
  Para verificar que se visualizan correctamente en el carrito de compras

  Background:
    Given el usuario navega a la página principal

  @add_products_to_cart
  Scenario Outline: Agregar varios productos al carrito desde la página de productos
    When accede a la página de productos
    And agrega los productos "<productOne>", "<productTwo>" y "<productThree>" al carrito
    And accede al carrito de compras desde la confirmación
    Then debe visualizar los productos "<productOne>", "<productTwo>" y "<productThree>" en el carrito

    Examples:
      | productOne | productTwo           | productThree  |
      | Blue Top   | Madame Top For Women | Stylish Dress |