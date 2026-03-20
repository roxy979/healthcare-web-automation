@LoginArcheSalud @TobeAutomated @LoginMedico
Feature:Login

  @Loginexitoso @TobeAutomated @Roxana

  Scenario: Usuario medico logueado exitosamente

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    When presiono boton de Iniciar sesion
    Then verifico que estoy en la homepage del medico

  @Loginfallido @TobeAutomated @Roxana
  Scenario Outline: Usuario medico con ingreso fallido

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    And ingreso con credenciales de usuario <usuario> y contraseña <password>
    When presiono boton de Iniciar sesion
    Then visualizo mensaje <mensaje> de error de ingreso


    Examples:
      | usuario                     | password      | mensaje                                                |
      | contrerasrosana7@gmail.com  | Crowdar*2026  | Usuario no encontrado. Verifica tus datos.             |
      | rsw0tbn56x@lnovic.com       | Estudio79@*   | Error en usuario o contraseña.                         |


  @Loginfallido @TobeAutomated @Roxana
  Scenario Outline: Usuario medico con ingreso fallido por campos incompletos

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    When ingreso con credenciales de usuario <usuario> y contraseña <password>
    Then visualizo mensajes <mensaje> de validacion

    Examples:
      | usuario               | password      | mensaje                                                |
      | rsw0tbn56x@lnovic.com | Crowdari      | La contraseña debe tener al menos un caracter especial |
      | rsw0tbn56x@lnovic.com | Estud@o       | La contraseña debe tener al menos 8 caracteres         |
      | rsw0tbn56xlnovic.com  | Crowdar*2026  | El email es inválido                                   |
      | rs                    | Crowdar*2026  | El email es inválido                                   |