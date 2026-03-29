@RegistroUsuariopaciente
Feature: Registro usuario

  Background:
    Given el usuario se encuentra en la pagina Arche Salud

  @Registrar @RegistroExitoso @Regression @Automated @Tobias
  Scenario Outline: El usuario realiza un registro exitoso con mail
    And el usuario hace click en el boton acceder
    And el usuario hace click en el boton Registrarte
    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    When el usuario hace click en el boton Crear Cuenta
    Then el usuario visualiza la home page
    Examples:

      | mail                      | pass      |
      | RegistroExitoso@gmail.com | 12345678@ |

  @Registrar @Registrar_Fallido @Regression @Automated @Tobias
  Scenario Outline: El usuario realiza un registro fallido con mail ya registrado
    And el usuario hace click en el boton acceder
    And el usuario hace click en el boton Registrarte
    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    When el usuario hace click en el boton Crear Cuenta
    Then el usuario visualiza la leyenda <leyend>
    Examples:

      | mail                     | pass      | leyend                                                      |
      | ArcheSaludTest@gmail.com | 01234567@ | Este email ya está registrado, intenta con inicio de sesión |

  @Registrar  @Registrar_Fallido @Regression @Automated @Tobias
  Scenario Outline: El usuario realiza registro fallido por campos incompletos
    And el usuario hace click en el boton acceder
    When el usuario hace click en el boton Registrarte
    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    Then el usuario visualiza la leyenda <leyend>
    Examples:
      | mail                   | pass      | leyend                                                 |
      | 3                      | 01234567@ | Email invalido                                         |
      | archeTesting@gmail.com | 1         | La contraseña debe tener al menos un caracter especial |