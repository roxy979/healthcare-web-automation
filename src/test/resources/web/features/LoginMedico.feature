@LoginArcheSalud @TobeAutomated @LoginMedico
Feature:Login

  Background:
    Given me encuentro en la pagina de ingreso medico de Arche Salud

  @Loginexitoso111 @TobeAutomated
  Scenario Outline: Usuario medico logueado exitosamente

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then verifico que estoy en la homepage

    Examples:
      | usuario                | password     |
      | rsw0tbn56x@lnovic.com  | Crowdar*2026 |


