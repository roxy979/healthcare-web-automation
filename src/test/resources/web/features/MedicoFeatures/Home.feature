@Carga_de_analisis  @Pacientes @ToBeAutomated
Feature:Estudios Medicos

  Background:
    Given el usuario se encuentra en la pagina Arche Salud
    And el usuario ingresa con el usuario contrerasrosana7@gmail.com y contraseña rosana7@gmail
    And el usuario presiona boton Iniciar sesion
    And el usuario verifica que esta en la homepage


  @UploadFile @ToBeAutomated
    #Caso no desarrollado por falta de tiempo
  Scenario: Cargar analisis de sangre del paciente


    And el usuario realiza click en boton Cargar Resultados
    When el usuario realiza la carga de analisis de sangre
    And El usuario importa el archivo ESTUDIOS_TESTS.pdf
    And el usuario selecciona la fecha 25 03 2026
    And  el usuario acepta la fecha seleccionada
    And presiono boton Guardar
   Then verifico el registro del archivo
