@LoginArcheSalud @Automated @Login_medico
Feature:Login

  Background:
    Given el usuario se encuentra en la pagina de ingreso medico

  @Login_exitoso @Automated @Regression

  Scenario: Usuario medico logueado exitosamente

    And el usuario ingresa con credenciales de usuario user y contraseña pass
    When el usuario presiona boton de Iniciar sesion
    Then el usuario verifica que esta en la homepage del medico

  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario medico con ingreso fallido

    And el usuario ingresa con credenciales de usuario <usuario> y contraseña <password>
    When el usuario presiona boton de Iniciar sesion
    Then el usuario visualiza mensaje <mensaje> de error de ingreso


    Examples:
      | usuario             | password  | mensaje                                                |
      | paciente@gmail.com  | 5555      | Usuario no encontrado. Verifica tus datos.             |
      | medico@gmail.com    | 4444      | Error en usuario o contraseña.                         |


  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario medico con ingreso fallido por campos incompletos

    When el usuario ingresa con credenciales de usuario <usuario> y contraseña <password>
    Then el usuario visualiza mensajes <mensaje> de validacion

    Examples:
      | usuario          | password | mensaje                                                |
      | medico@gmail.com | 1111     | La contraseña debe tener al menos un caracter especial |
      | medico@gmail.com | 4444*    | La contraseña debe tener al menos 8 caracteres         |
      | medicogmail.com  | 5555     | El email es inválido                                   |
      | rs               | 5555     | El email es inválido                                   |