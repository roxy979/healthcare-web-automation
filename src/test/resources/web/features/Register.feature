@Registro
Feature: User Register

  Background:
    Given me encuentro en la pagina Arche Salud

  @Registro @RegistroExitoso @Smoke @Automated
  Scenario Outline: Registro usuario exitoso con mail
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    When hago click en el boton Crear Cuenta
    Then visualizo la pagina del triage
    Examples:

      | mail                  | pass      |
      | tobiasfab30@gmail.com | 12345678@ |

