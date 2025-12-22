@CompraSaucedemo
Feature: Compra de productos

  Background:

    Given me encuentro en la pagina de Saucedemo
    And ingreso con el usuario standard_user y la password secret_sauce
    And presiono boton login
    And verifico que estoy en la homepage
    And realizo click en el boton add to cart del producto Sauce Labs Backpack
    And realizo click en el boton add to cart del producto Sauce Labs Fleece Jacket
    And visualizo que el contador del carrito tiene valor 2
    And verifico que el carrito contiene los productos seleccionados


  Scenario: Compra completa y validación de datos

    When presiono el boton checkout
    And completo nombre Pangal, apellido Andrade y CP 5000
    And visualizo los productos por adquirir
    Then verifico que he finalizo la compra

