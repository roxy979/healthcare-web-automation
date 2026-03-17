@Pacientes @ToBeAutomated @Roxana
Feature:Pacientes

 Background:
  Given me encuentro en la pagina de ingreso medico de Arche Salud
  And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And presiono boton de Iniciar sesion
  And verifico que estoy en la homepage del medico

 Scenario: Buscar Paciente
  When ingreso con el nombre ROSANA CORTEZ del paciente
  And presiono boton
  Then visualizo pagina de Expediente del paciente