@ExpedientesClinicos @Pacientes @ToBeAutomated
Feature:Expedientes Clinicos

 Background:

  Given me encuentro en la pagina de ingreso medico de Arche Salud
  And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And presiono boton de Iniciar sesion
  And verifico que estoy en la homepage del medico
  And ingreso con el nombre Laura Garcia del paciente
  And presiono boton
  And visualizo pagina de Expediente del paciente

 @CancelarRegistro @TobeAutomated
 Scenario: Completar y cancelar el registro de informacion personal del paciente

  When me encuentro en la seccion Informacion personal
  And presiono boton Editar
  And selecciono opcion Género femenino en campo genero
  And selecciono opcion Femenino en campo sexo
  And selecciono opcion A+ del factor Rh
  And ingreso documento 24252525
  And ingreso 12101970 en campo Fecha de nacimiento
  And selecciono opcion Casado/a en campo Estado civil
  And selecciono opcion Argentina en campo Nacionalidad
  And selecciono opcion Chaco en campo Provincia
  And ingreso ciudad Capital en campo Ciudad
  And ingreso direccion Bv Illia 200 en campo Direccion
  And ingreso CP 5000 en campo Codigo Postal
  And presiono boton Cancelar
  Then visualizo el formulario sin cambios


 @RegistrarDatos @TobeAutomated @Roxana
 Scenario: Completar y registrar informacion personal del paciente

  When me encuentro en la seccion Informacion personal
  And presiono boton Editar
  And selecciono opcion Género masculino en campo genero
  And selecciono opcion Masculino en campo sexo
  And selecciono opcion A+ del factor Rh
  And ingreso documento 27000000
  And ingreso 12101970 en campo Fecha de nacimiento
  And selecciono opcion Soltero/a en campo Estado civil
  And selecciono opcion Argentina en campo Nacionalidad
  And selecciono opcion Chaco en campo Provincia
  And ingreso ciudad Capital en campo Ciudad
  And ingreso direccion Bv Illia en campo Direccion
  And ingreso CP 5000 en campo Codigo Postal
  And presiono boton Enviar
  Then visualizo informacion registrada

 @CancelarRegistroDatosAntr
 Scenario: Completar y cancelar registro de datos antropométricos

  When me encuentro en la seccion Datos Antropométricos
  And presiono boton agregar
  And ingreso el valor 100 en campo Peso
  And ingreso el valor 150 en campo Altura
  And presiono boton Cancelar del modal
  Then visualizo que no registraron datos


 @RegistrarDatosAntr
 Scenario: Completar y registrar datos antropométricos

  When me encuentro en la seccion Datos Antropométricos
  And presiono boton agregar
  And ingreso el valor 100 en campo Peso
  And ingreso el valor 150 en campo Altura
  And presiono boton Enviar del modal
  Then visualizo mensaje de datos registrados


  @RevisarTriageAceptado

  Scenario: Revisar Triague y aprobarlo

   When cuando presiono la solapa Plan Farmacologico
   And presiono boton para revisar triague

@Ordenes

Scenario: Validar que no existen ordenes existentes

 When cuando presiono la solapa Ordenes
 Then visualizo que no existen ordenes registradas
