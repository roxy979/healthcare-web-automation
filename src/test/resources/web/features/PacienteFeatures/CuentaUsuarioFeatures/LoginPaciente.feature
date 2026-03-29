@LoginArcheSalud @Automated  @Login_paciente
Feature:Login

  Background:
    Given el usuario se encuentra en la pagina Arche Salud

  @Login_exitoso @Automated @Regression
  Scenario Outline: Usuario logueado exitosamente

    And  el usuario ingresa con el usuario <usuario> y contraseña <password>
    When el usuario presiona boton Iniciar sesion
    Then el usuario verifica que esta en la homepage

    Examples:
      | usuario                     | password      |
      | contrerasrosana7@gmail.com  | rosana7@gmail |
      | sarakey@gmail.com           | pruebaarche@  |

  @Login_fallido @Automated @Regression
  Scenario Outline: Usuario con ingreso fallido

    And el usuario ingresa con el usuario <usuario> y contraseña <password>
    When el usuario presiona boton Iniciar sesion
    Then el usuario visualiza mensaje <mensaje> de ingreso incorrecto

    Examples:
      | usuario                     | password      | mensaje                           |
      | contrerasrosana7@gmail.com  | ro4444@gmail  | Email o la contraseña incorrectos |
      | sarakey@gmail.com           | Estudio79@*   | Email o la contraseña incorrectos |

  @Login_fallido @Automated @Validar_campos @Regression
  Scenario Outline: Usuario medico con ingreso fallido por campos incompletos

    When el usuario ingresa con el usuario <usuario> y contraseña <password>
    Then el usuario visualiza mensajes <mensaje> de validacion de campos

    Examples:
      | usuario                    | password      | mensaje                                                |
      | contrerasrosana7@gmail.com | Crowdari      | La contraseña debe tener al menos un caracter especial |
      | contrerasrosana7@gmail.com | Estud@o       | La contraseña debe tener al menos 8 caracteres         |
      | contrerasrosana7gmail.com  | Crowdar*2026  | Email invalido                                  |
      | co                         | Crowdar*2026  | Email invalido                                   |