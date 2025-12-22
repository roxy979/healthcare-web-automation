@AgregarProductosSaucedemo
Feature:Productos

  Scenario: Agregar productos al carrito

    Given me encuentro en la pagina de Saucedemo
    And ingreso con el usuario standard_user y la password secret_sauce
    And presiono boton login
    And verifico que estoy en la homepage
    When realizo click en el boton add to cart del producto Sauce Labs Backpack
    And realizo click en el boton add to cart del producto Sauce Labs Fleece Jacket
    And visualizo que el contador del carrito tiene valor 2
    Then verifico que el carrito contiene los productos seleccionados




