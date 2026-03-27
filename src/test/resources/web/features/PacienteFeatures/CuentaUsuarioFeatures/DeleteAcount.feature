@EliminarCuenta @Eliminar_cuenta_paciente
Feature: User Register

  Background:
    Given el usuario se encuentra en la pagina Arche Salud

  @EliminarCuenta @Regresion @Automated @Tobias
  Scenario Outline: Borro una cuenta registrada
    And hago click boton acceder
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo contraseña con <pass>
    And hago click en el boton Crear Cuenta
    And visualizo la home page
    And hago click en el boton Perfil
    And hago click en el boton eliminar mi cuenta
    When hago click en el boton Si, eliminar
    Then visualizo la pagina de Arche salud
    Examples:

      | mail                        | pass      |
      | tobias_fabi30@hotmail.com   | 12345678@ |

  @EliminarCuenta @CancelarBorrarCuenta @Regresion @Automated @Tobias
  Scenario Outline: Borro una cuenta registrada
    And hago click boton acceder
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo contraseña con <pass>
    And hago click en el boton Crear Cuenta
    And visualizo la home page
    And hago click en el boton Perfil
    And hago click en el boton eliminar mi cuenta
    When hago click en el boton cancelar
    Then visualizo la pagina de Perfil
    Examples:

      | mail                        | pass      |
      | tobias_fabi30@hotmail.com   | 12345678@ |
