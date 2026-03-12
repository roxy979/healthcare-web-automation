@LogoutArcheSalud @TobeAutomated @Loginpaciente
Feature:Logout

  Background:
    Given me encuentro en la pagina Arche Salud

  @Loginexitoso @TobeAutomated
  Scenario Outline: Usuario logueado exitosamente

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then verifico que estoy en la homepage

    Examples:
      | usuario                     | password      |
      | contrerasrosana7@gmail.com  | rosana7@gmail |
      | estudiosrocon@gmail.com     | Estudio79@*   |

  @Loginfallido @TobeAutomated
  Scenario Outline: Usuario con ingreso fallido

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then visualizo mensaje <mensaje> de ingreso incorrecto

    Examples:
      | usuario                     | password      | mensaje                           |
      | contrerasrosana7@gmail.com  | ro4444@gmail  | Email o la contraseña incorrectos |
      | estudiosrn@gmail.com        | Estudio79@*   | Email o la contraseña incorrectos |