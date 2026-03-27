@web @balance @Registro @correo @claudia 
Feature: Registro de cuenta con correo en Balance
  Como paciente nuevo
  Quiero crear una cuenta con mi correo electrónico
  Para comenzar mi tratamiento en Balance

 @positivo @regresion @smoke
  Scenario: Registro exitoso de paciente con correo válido
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And ve los campos "Tu E-mail" y "Crea una contraseña"
    When ingresa un correo válido en el campo "Tu E-mail"
    And ingresa una contraseña válida que cumple los requisitos mínimos
    And hace clic en el botón "Crear cuenta"
    Then el sistema crea la cuenta correctamente
    And el usuario es redirigido al panel inicial de Balance

  @negativo @validacion @regresion
  Scenario: Mensaje de error por correo inválido al ingresar el dato
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And ve el campo "Tu E-mail"
    When ingresa un correo inválido en el campo "Tu E-mail"
    Then se muestra el mensaje de error "Email inválido"
    And el campo "Tu E-mail" se resalta en rojo
    And el botón "Crear cuenta" permanece deshabilitado
    
  @negativo @camposVacios @regresion
  Scenario: No se puede crear cuenta con campos vacíos
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And deja vacíos los campos "Tu E-mail" y "Crea una contraseña"
    Then el botón "Crear cuenta" permanece deshabilitado
    And el sistema no permite continuar con el registro
    
  @negativo @correoExistente @regresion
  Scenario: Registro fallido con correo ya registrado
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And ve el campo "Tu E-mail"
    When ingresa en "Tu E-mail" un correo electrónico que ya está registrado en Balance
    And ingresa una contraseña válida en el campo "Crea una contraseña"
    And hace clic en el botón "Crear cuenta"
    Then el sistema no crea la cuenta
    And se muestra el mensaje "Este email ya está registrado, intenta con inicio de sesión"
    And el botón "Crear cuenta" permanece deshabilitado
    And se sugiere al usuario ir a "Iniciar sesión"

  @Registro @regresion @claudia
  Scenario: Validar que el correo es obligatorio
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And deja vacío el campo "Tu E-mail"
    And completa una contraseña válida en el campo "Crea una contraseña"
    When intenta hacer clic en el botón "Crear cuenta"
    Then el botón "Crear cuenta" permanece deshabilitado
    And el sistema no permite continuar con el registro
    
  @Registro @regresion @claudia
  Scenario: Validar que la contraseña es obligatoria
    Given que el usuario se encuentra en la pantalla "Crea tu cuenta y comienza tu tratamiento"
    And ingresa un correo válido en el campo "Tu E-mail"
    And deja vacío el campo "Crea una contraseña"
    When intenta hacer clic en el botón "Crear cuenta"
    Then el botón "Crear cuenta" permanece deshabilitado
    And el sistema no permite continuar con el registro  
    
    
    
    
    
    
    
    
    