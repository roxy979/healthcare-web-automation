@EliminarCuenta
Feature: User Register

  Background:
    Given el usuario se encuentra en la pagina Arche Salud


  @Eliminar_cuenta_paciente @Regression @Automated @Tobias
  Scenario Outline: El usuario elimina una cuenta registrada
    And el usuario hace click en el boton acceder
    And el usuario hace click en el boton Registrarte
    And el usuario setea el campo email con <mail>
    And el usuario setea el campo contraseña con <pass>
    And el usuario hace click en el boton Crear Cuenta
    And el usuario visualiza la home page
    And el usuario hace click en el boton Perfil
    And el usuario hace click en el boton eliminar mi cuenta
    When el usuario hace click en el boton Si, eliminar
    Then el usuario visualiza la pagina de Arche salud
    Examples:

      | mail                                 | pass      |
      | EliminacionCuentaExitosa@hotmail.com | 12345678@ |

  @Eliminacion_Cancelar @Regression @Automated @Tobias
  Scenario Outline: El usuario ingresa a eliminar usuario y cancela su eliminacion
    And  el usuario ingresa con el usuario <mail> y contraseña <pass>
    And el usuario presiona boton Iniciar sesion
    And el usuario visualiza la home page
    And el usuario hace click en el boton Perfil
    And el usuario hace click en el boton eliminar mi cuenta
    When el usuario hace click en el boton cancelar
    Then el usuario visualiza la pagina de Perfil




    Examples:

      | mail                     | pass      |
      | ArcheSaludTest@gmail.com | 12345678@ |
