@ExpedientesClinicos @Pacientes @ToBeAutomated
Feature:Expedientes Clinicos

  Background:

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And presiono boton de Iniciar sesion
    And verifico que estoy en la homepage del medico
    And ingreso con el nombre Cat Gpt del paciente
    And presiono boton
    And visualizo pagina de Expediente del paciente

  @RevisarTriageAceptado

  Scenario: Asignar Plan Farmacologico

   When cuando presiono la solapa Plan Farmacologico
    And presiono boton para revisar triage
    And apruebo el triage
    And presiono boton para revisar estudios clinicos
    And valido el estudio de analisis de sangre
    And valido el estudio de analisis de orina
    And apruebo los estudios clinicos
    And asigno plan farmacologico
    Then visualizo plan asignado