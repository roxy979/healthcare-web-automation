@ExpedientesClinicos @Pacientes @ToBeAutomated @Roxana
Feature:Expedientes Clinicos

 Background:
  Given me encuentro en la pagina de ingreso medico de Arche Salud
  And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And presiono boton de Iniciar sesion
  And verifico que estoy en la homepage del medico
  And ingreso con el nombre ROSANA CORTEZ del paciente
  And presiono boton
  And visualizo pagina de Expediente del paciente

 Scenario: Completar informacion personal del paciente
  When completo los campos de Informacion personal
  Then visualizo la informacion personal del paciente actualizada