@web @balance @Login_paciente @correo @claudia

Feature: Inicio de sesión con correo en Balance
  Como paciente registrado
  Quiero iniciar sesión con mi correo electrónico y contraseña
  Para acceder a mi cuenta en Balance

  @positivo @regresion @smoke
  Scenario: Inicio de sesión exitoso con credenciales válidas
    Given que el usuario se encuentra en la pantalla "Bienvenido de nuevo"
    And ve los campos "Correo electrónico" y "Tu contraseña"
    When ingresa un correo registrado en el campo "Correo electrónico"
    And ingresa la contraseña correcta en el campo "Tu contraseña"
    And hace clic en el botón "Iniciar sesión"
    Then el sistema permite el acceso
    And el usuario es redirigido al panel inicial de Balance
    
  @web @balance @login @correo @negativo @validacion @regresion
  Scenario: Mensaje de error por contraseña sin carácter especial
    Given que el usuario se encuentra en la pantalla "Bienvenido de nuevo"
    And ingresa un correo registrado en el campo "Correo electrónico"
    And ingresa en "Tu contraseña" una contraseña que no contiene carácter especial
    When intenta iniciar sesión
    Then se muestra el mensaje "La contraseña debe tener al menos un caracter especial"
    And el botón "Iniciar sesión" permanece deshabilitado
    And el sistema no permite el acceso
    
  @web @balance @login @correo @negativo @regresion
  Scenario: Inicio de sesión fallido con credenciales incorrectas
    Given que el usuario se encuentra en la pantalla "Bienvenido de nuevo"
    And ingresa un correo registrado en el campo "Correo electrónico"
    And ingresa una contraseña incorrecta en el campo "Tu contraseña"
    When hace clic en el botón "Iniciar sesión"
    Then el sistema no permite el acceso
    And se muestra el mensaje "Email o la contraseña incorrectos"
    And el botón "Iniciar sesión" permanece deshabilitado