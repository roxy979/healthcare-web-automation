@LoginArcheSalud @TobeAutomated
Feature:Login

  Background:
    Given me encuentro en la pagina Arche Salud

  @loginexitoso
  Scenario Outline: Usuario logueado exitosamente

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then verifico que estoy en la homepage

    Examples:
      | usuario                     | password      |
      | contrerasrosana7@gmail.com  | rosana7@gmail |
      | estudiosrocon@gmail.com     | Estudio79@*   |