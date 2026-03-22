@ExpedientesClinicos @Pacientes @ToBeAutomated
Feature:Expedientes Clinicos

  Background:

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And presiono boton de Iniciar sesion
    And verifico que estoy en la homepage del medico
    And ingreso con el nombre Tobías Barrios del paciente
    And presiono boton
    And visualizo pagina de Expediente del paciente

  @Ordenesvacias  @ToBeAutomated

  Scenario: Validar que no existen recetas asignadas

    When cuando presiono la solapa Ordenes
    Then visualizo que no existen ordenes registradas


  @OrdenesExistentes  @ToBeAutomated

  Scenario: Validar que existen recetas asignadas

    When cuando presiono la solapa Ordenes
    Then visualizo que existen ordenes registradas