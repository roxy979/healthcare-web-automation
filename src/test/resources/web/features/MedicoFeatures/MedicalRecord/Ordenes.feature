@ExpedientesClinicos @Ordenes @Pacientes
Feature:Expedientes Clinicos

  Background:

    Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
    And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And el usuario presiona boton de Iniciar sesion
    And el usuario verifica que esta en la homepage del medico
    And el usuario ingresa con el nombre Maria de los Milagros test del paciente
    And el usuario presiona boton
    And el usuario visualiza pagina de Expediente del paciente

  @Ordenesvacias @Consultar @Automated @Regression

  Scenario: Validar que no existen recetas asignadas

    When el usuario presiona la solapa Ordenes
    Then el usuario visualiza que no existen ordenes registradas


  @OrdenesExistentes @ConsultarS @Automated @Regression

  Scenario: Validar que existen recetas asignadas

    When el usuario presiona la solapa Ordenes
    Then el usuario visualiza que existen ordenes registradas