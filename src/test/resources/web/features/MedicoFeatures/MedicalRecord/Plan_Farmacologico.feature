@ExpedientesClinicos @Pacientes @Plan_farmacologico @ToBeAutomated
Feature:Expedientes Clinicos

  Background:

    Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
    And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And el usuario presiona boton de Iniciar sesion
    And el usuario verifica que esta en la homepage del medico
    And el usuario ingresa con el nombre Ana Casanova del paciente
    And el usuario presiona boton
    And el usuario visualiza pagina de Expediente del paciente

  @RevisarTriageAceptado @ToBeAutomated

  #Caso no desarrollado por inestabilidad del sistema y falta de tiempo
  Scenario: Asignar Plan Farmacologico

   When el usuario presiona la solapa Plan Farmacologico
    And el usuario presiona boton para revisar triage
    And el usuario aprueba el triage
    And el usuario presiona boton para revisar estudios clinicos
    And el usuario valida el estudio de analisis de sangre
    And el usuario valida el estudio de analisis de orina
    And el usuario aprueba los estudios clinicos
    And el usuario asigna plan farmacologico WEGOVY con dosis 0.25 mg
    Then el usuario confirma la asignacion del plan farmacologico