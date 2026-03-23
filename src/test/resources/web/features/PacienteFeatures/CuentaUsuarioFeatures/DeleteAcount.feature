@BorrarCuenta
Feature: User Register

  Background:
    Given me encuentro en la pagina Arche Salud

  @BorrarCuenta @Regresion @Automated @Tobias
  Scenario Outline: Borro una cuenta registrada
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    And hago click en el boton Crear Cuenta
    And visualizo la home page
    And hago click en el boton Perfil
    And hago click en el boton eliminar mi cuenta
    When hago click en el boton Si, eliminar
    Then visualizo la pagina de Arche salud
    Examples:

      | mail                        | pass      |
      | tobias_fabi30@hotmail.com   | 12345678@ |
