@LoginArcheSalud @TobeAutomated @LoginPaciente
Feature:Login

  Background:
    Given me encuentro en la pagina Arche Salud

  @Loginexitoso @TobeAutomated @Roxana
  Scenario Outline: Usuario logueado exitosamente

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then verifico que estoy en la homepage

    Examples:
      | usuario                     | password      |
      | contrerasrosana7@gmail.com  | rosana7@gmail |
      | estudiosrocon@gmail.com     | Estudio79@*   |

  @Loginfallido @TobeAutomated @Roxana
  Scenario Outline: Usuario con ingreso fallido

    And ingreso con el usuario <usuario> y contraseña <password>
    When presiono boton Iniciar sesion
    Then visualizo mensaje <mensaje> de ingreso incorrecto

    Examples:
      | usuario                     | password      | mensaje                           |
      | contrerasrosana7@gmail.com  | ro4444@gmail  | Email o la contraseña incorrectos |
      | estudiosrn@gmail.com        | Estudio79@*   | Email o la contraseña incorrectos |

  @Loginfallido @TobeAutomated @Roxana
  Scenario Outline: Usuario medico con ingreso fallido por campos incompletos

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    When ingreso con credenciales de usuario <usuario> y contraseña <password>
    Then visualizo mensajes <mensaje> de validacion de campos

    Examples:
      | usuario                    | password      | mensaje                                                |
      | contrerasrosana7@gmail.com | Crowdari      | La contraseña debe tener al menos un caracter especial |
      | contrerasrosana7@gmail.com | Estud@o       | La contraseña debe tener al menos 8 caracteres         |
      | contrerasrosana7gmail.com  | Crowdar*2026  | El email es inválido                                   |
      | co                         | Crowdar*2026  | El email es inválido                                   |