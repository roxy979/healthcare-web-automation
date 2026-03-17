@Registro
Feature: User Register

  Background:
    Given me encuentro en la pagina Arche Salud

  @Registro @RegistroExitoso @Smoke @Automated @Tobias
  Scenario Outline: Registro usuario exitoso con mail
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    When hago click en el boton Crear Cuenta
    Then visualizo la pagina del triage
    Examples:

      | mail                        | pass      |
      | tobiasfab30@gmail.com       | 12345678@ |
      | tobias_fabian30@hotmail.com | 12345678@ |

  @Registro @RegistroFallido @Smoke @Automated @Tobias
  Scenario Outline: Registro usuario fallido con mail ya registrado
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    When hago click en el boton Crear Cuenta
    Then visualizo la leyenda <leyend>
    Examples:

      | mail                      | pass        | leyend                                                      |
      | tobias.fabiaan0@gmail.com | Tobiasxp44@ | Este email ya está registrado, intenta con inicio de sesión |

  @Registro @RegistrosFallidos @Smoke @Automated @Tobias
  Scenario Outline: Registro de usuario fallido por campos incompletos
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    Then visualizo la leyenda <leyend>
    Examples:
      | mail                      | pass        | leyend                                                      |
      | 3                         | Tobiasxp44@ | Email invalido                                              |
      | tobias.fabiaan0@gmail.com | 1           | La contraseña debe tener al menos un caracter especial      |