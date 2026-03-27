@EliminarCuenta @Eliminar_cuenta_paciente
Feature: User Register

  Background:
    Given el usuario se encuentra en la pagina Arche Salud
    And el usuario hace click en el boton acceder
    And el usuario hace click en el boton Registrarte

  @EliminarCuenta @Regresion @Automated @Tobias
  Scenario Outline: El usuario elimina una cuenta registrada
    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    And el usuario hace click en el boton Crear Cuenta
    And el usuario visualiza la home page
    And el usuario hace click en el boton Perfil
    And el usuario hace click en el boton eliminar mi cuenta
    When el usuario hace click en el boton Si, eliminar
    Then el usuario visualiza la pagina de Arche salud
    Examples:

      | mail                           | pass      |
      | EliminacionExitosa@hotmail.com | 12345678@ |

  @EliminarCuenta @CancelarBorrarCuenta @Regresion @Automated @Tobias
  Scenario Outline: El usuario crea un usuario y cancela su eliminacion

    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    And el usuario hace click en el boton Crear Cuenta
    And el usuario visualiza la home page
    And el usuario hace click en el boton Perfil
    And el usuario hace click en el boton eliminar mi cuenta
    When el usuario hace click en el boton cancelar
    Then el usuario visualiza la pagina de Perfil




    Examples:

      | mail                             | pass      |
      | EliminacionCancelada@hotmail.com | 12345678@ |
