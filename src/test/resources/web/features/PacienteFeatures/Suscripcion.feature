#Caso no desarrollado por inestabilidad del sistema y falta de tiempo
@Suscripcion @SuscripcionExitoso @toBeAutomated

Feature: Suscripcion usuario paciente

  Scenario: El usuario se suscribe exitosamente al programa
    When el usuario visualiza la pagina de primera consulta
    And el usuario hace click en el boton Paga con mercado pago
    And el usuario hace click en el boton siguiente
    And el usuario selecciona una fecha para la cita
    And el usuario selecciona un horario
