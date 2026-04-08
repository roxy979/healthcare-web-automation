@LoginArcheSalud @Automated  @Login_paciente
Feature:Login

  Background:
    Given el usuario se encuentra en la pagina healthy

  @Login_exitoso @Automated @Regression
  Scenario Outline: Usuario logueado exitosamente

    And  el usuario ingresa con el usuario <usuario> y contraseña <password>
    When el usuario presiona boton Iniciar sesion
    Then el usuario verifica que esta en la homepage

    Examples:
      | usuario             | password |
      | paciente@gmail.com  | 2222     |
      | paciente2@gmail.com | prueba   |

  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario con ingreso fallido

    And el usuario ingresa con el usuario <usuario> y contraseña <password>
    When el usuario presiona boton Iniciar sesion
    Then el usuario visualiza mensaje <mensaje> de ingreso incorrecto

    Examples:
      | usuario             | password  | mensaje                           |
      | paciente@gmail.com  | 2223      | Email o la contraseña incorrectos |
      | paciente2@gmail.com | prueba    | Email o la contraseña incorrectos |

  @Login_fallido @Automated @Validar_campos @Regression
  Scenario Outline: Usuario con ingreso fallido por campos incompletos

    When el usuario ingresa con el usuario <usuario> y contraseña <password>
    Then el usuario visualiza mensajes <mensaje> de validacion de campos

    Examples:
      | usuario            | password  | mensaje                                                |
      | paciente@gmail.com | 1212      | La contraseña debe tener al menos un caracter especial |
      | paciente@gmail.com | Estud@o   | La contraseña debe tener al menos 8 caracteres         |
      | pacientegmail.com  | Estud@o   | Email invalido                                         |
      | co                 | Estud@o   | Email invalido                                         |