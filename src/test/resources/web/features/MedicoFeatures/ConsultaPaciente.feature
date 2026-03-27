@Pacientes @Automated
Feature:Pacientes

 Background:
  Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
  And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And el usuario presiona boton de Iniciar sesion
  And el usuario verifica que esta en la homepage del medico

 Scenario: Buscar Paciente
  When el usuario ingresa con el nombre Milagros Domato del paciente
  And el usuario presiona boton
  Then el usuario visualiza pagina de Expediente del paciente