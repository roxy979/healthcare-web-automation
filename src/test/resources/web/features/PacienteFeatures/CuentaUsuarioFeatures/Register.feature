@RegistroUsuariopaciente 
Feature: Registro usuario

  Background:
    Given me encuentro en la pagina Arche Salud

  @Registro @RegistroExitoso @Smoke @Automated @Tobias
  Scenario Outline: Registro usuario exitoso con mail
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    When hago click en el boton Crear Cuenta
    Then visualizo la home page
    Examples:

      | mail                            | pass      |
      | crowdarArche@gmail.com          | 12345678@ |
      | crowdarArchePruebas@hotmail.com | 12345678@ |

  @Registro @RegistroFallido @Smoke @Automated @Tobias
  Scenario Outline: Registro usuario fallido con mail ya registrado
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    When hago click en el boton Crear Cuenta
    Then visualizo la leyenda <leyend>
    Examples:

      | mail                   | pass      | leyend                                                      |
      | archeTesting@gmail.com | 01234567@ | Este email ya está registrado, intenta con inicio de sesión |

  @Registro @RegistrosFallidos @Smoke @Automated @Tobias
  Scenario Outline: Registro de usuario fallido por campos incompletos
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    Then visualizo la leyenda <leyend>
    Examples:
      | mail                   | pass      | leyend                                                 |
      | 3                      | 01234567@ | Email invalido                                         |
      | archeTesting@gmail.com | 1         | La contraseña debe tener al menos un caracter especial |