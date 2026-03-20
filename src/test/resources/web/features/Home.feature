@EstudiosMedicosPaciente @ToBeAutomated @UploadFile
Feature:Estudios Medicos

  Background:
    Given me encuentro en la pagina Arche Salud
    And ingreso con el usuario contrerasrosana7@gmail.com y contraseña rosana7@gmail
    And presiono boton Iniciar sesion
    And verifico que estoy en la homepage

  @UploadFile
  Scenario: Cargar analisis de sangre del paciente

    And realizo click en boton Cargar Resultados
    When realizo la carga de analisis de sangre
    And El usuario importa el archivo ESTUDIOS_TESTS.pdf
    And selecciono la fecha de los analisis
    And presiono boton Guardar
   Then verifico el registro del archivo

  #@UploadFileurine
  #Scenario: Cargar analisis de orina del paciente

    #And realizo click en boton Cargar Resultados
    #When realizo la carga de analisis de orina
    #And El usuario importa el archivo ESTUDIOS_TESTS.pdf
    #And selecciono la fecha de los analisis
    #And presiono boton Guardar
    #Then verifico el registro del archivo