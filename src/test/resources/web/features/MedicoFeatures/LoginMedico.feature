@LoginArcheSalud @Automated @Login_medico
Feature:Login

  Background:
    Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud

  @Login_exitoso @Automated @Regression

  Scenario: Usuario medico logueado exitosamente

    And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    When el usuario presiona boton de Iniciar sesion
    Then el usuario verifica que esta en la homepage del medico

  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario medico con ingreso fallido

    And el usuario ingresa con credenciales de usuario <usuario> y contraseña <password>
    When el usuario presiona boton de Iniciar sesion
    Then el usuario visualiza mensaje <mensaje> de error de ingreso


    Examples:
      | usuario                     | password      | mensaje                                                |
      | contrerasrosana7@gmail.com  | Crowdar*2026  | Usuario no encontrado. Verifica tus datos.             |
      | rsw0tbn56x@lnovic.com       | Estudio79@*   | Error en usuario o contraseña.                         |


  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario medico con ingreso fallido por campos incompletos

    When el usuario ingresa con credenciales de usuario <usuario> y contraseña <password>
    Then el usuario visualiza mensajes <mensaje> de validacion

    Examples:
      | usuario               | password      | mensaje                                                |
      | rsw0tbn56x@lnovic.com | Crowdari      | La contraseña debe tener al menos un caracter especial |
      | rsw0tbn56x@lnovic.com | Estud@o       | La contraseña debe tener al menos 8 caracteres         |
      | rsw0tbn56xlnovic.com  | Crowdar*2026  | El email es inválido                                   |
      | rs                    | Crowdar*2026  | El email es inválido                                   |