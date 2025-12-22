@LoginSaucedemo
Feature:Login Saucedemo

  Background:
    Given me encuentro en la pagina de Saucedemo

  @Loginexitoso
    Scenario Outline: Usuario logueado exitosamente

    And ingreso con el usuario <usuario> y la password <password>
    When presiono boton login
    Then verifico que estoy en la homepage

    Examples:
      | usuario                 | password     |
      | standard_user           | secret_sauce |
      | problem_user            | secret_sauce |
      | performance_glitch_user | secret_sauce |
      | error_user              | secret_sauce |
      | visual_user             | secret_sauce |

  @Loginfallido
    Scenario Outline: Usuario logueado bloqueado

    And ingreso con el usuario <usuario> y la password <password>
    When presiono boton login
    Then visualizo el mensaje <mensaje> de ingreso incorrecto

    Examples:
      | usuario                   | password               | mensaje                                                                  |
      | locked_out_user           | secret_sauce           | Epic sadface: Sorry, this user has been locked out.                      |
      | standard_userstandard_user| secret_sauce           | Epic sadface: Username and password do not match any user in this service|
      |                           | secret_sauce           | Epic sadface: Username is required                                       |
      | standard_userstandard_user|                        | Epic sadface: Password is required                                       |
      |                           |                        | Epic sadface: Username is required                                       |
      | standard_user             |secret_saucesecret_sauce| Epic sadface: Username and password do not match any user in this service|
      | standard_user             |pagina                  | Epic sadface: Username and password do not match any user in this service|