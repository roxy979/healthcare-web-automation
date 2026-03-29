@Pacientes @Consultar
Feature:Pacientes

 Background:
  Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
  And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And el usuario presiona boton de Iniciar sesion
  And el usuario verifica que esta en la homepage del medico

  @BusquedaPaciente @Automated @Regression
  Scenario: Buscar Paciente existente

  When el usuario ingresa con el nombre Sara Key del paciente
  And el usuario presiona boton
  Then el usuario visualiza pagina de Expediente del paciente

 @BusquedaPacienteInexistente @Automated @Regression
 Scenario: Buscar Paciente no existente

  When el usuario ingresa con el nombre Sonia Castro del paciente
  Then el usuario visualiza que no existe el paciente ingresado