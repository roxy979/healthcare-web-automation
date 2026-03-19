@EstudiosMedicosPaciente @ToBeAutomated @UploadFile
Feature:Estudios Medicos

  Background:
    Given me encuentro en la pagina Arche Salud
    And ingreso con el usuario estudiosrocon@gmail.com  y contraseña Estudio79@*
    And presiono boton Iniciar sesion
    And verifico que estoy en la homepage

  @UploadFile
  Scenario: Cargar estudios medicos del paciente

    And realizo click en boton Cargar Resultados
    When realizo la carga de analisis de sangre
    And El usuario importa el archivo ESTUDIOS_TESTS.pdf
    #And presiono boton subir archivo
    #And presiono boton Guardar
   #Then verifico el registro del archivo
