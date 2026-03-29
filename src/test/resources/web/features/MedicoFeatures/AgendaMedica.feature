@AgendaMedica @ToBeAutomated
Feature:Agenda
    #Caso no desarrollado por inestabilidad del sistema y falta de tiempo
  Scenario: Eliminar Horario

    Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
    And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And el usuario presiona boton de Iniciar sesion
    And el usuario verifica que esta en la homepage del medico
    When el usuario realiza click en el boton Configurar horarios
    And el usuario presiona icono Eliminar
    And el usuario presiona boton Aceptar
    Then el usuario verifica que se elimino horario
