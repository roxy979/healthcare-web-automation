@ExpedientesClinicos @Resumen @Pacientes
Feature:Expedientes Clinicos

 Background:

  Given el usuario se encuentra en la pagina de ingreso medico de Arche Salud
  And el usuario ingresa con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
  And el usuario presiona boton de Iniciar sesion
  And el usuario verifica que esta en la homepage del medico
  And el usuario ingresa con el nombre Susana Gimenez del paciente
  And el usuario presiona boton
  And el usuario visualiza pagina de Expediente del paciente

 @CancelarRegistro @Resumen @Cancelar @Automated @Regression
 Scenario: Completar y cancelar el registro de informacion personal del paciente

  When el usuario se encuentra en la seccion Informacion personal
  And el usuario presiona boton Editar
  And el usuario selecciona opcion Género femenino en campo genero
  And el usuario selecciona opcion Femenino en campo sexo
  And el usuario selecciona opcion A+ del factor Rh
  And el usuario ingresa documento 24252525
  And el usuario ingresa 12101970 en campo Fecha de nacimiento
  And el usuario selecciona opcion Casado/a en campo Estado civil
  And el usuario selecciona opcion Argentina en campo Nacionalidad
  And el usuario selecciona opcion Chaco en campo Provincia
  And el usuario ingresa ciudad Capital en campo Ciudad
  And el usuario ingresa direccion Bv Illia 200 en campo Direccion
  And el usuario ingresa CP 5000 en campo Codigo Postal
  And el usuario presiona boton Cancelar
  Then el usuario visualiza el formulario sin cambios


 @RegistrarDatos @Resumen @Registrar @Automated @Regression
 Scenario: Completar y registrar informacion personal del paciente

  When el usuario se encuentra en la seccion Informacion personal
  And el usuario presiona boton Editar
  And el usuario selecciona opcion Género masculino en campo genero
  And el usuario selecciona opcion Masculino en campo sexo
  And el usuario selecciona opcion A+ del factor Rh
  And el usuario ingresa documento 27000000
  And el usuario ingresa 12101970 en campo Fecha de nacimiento
  And el usuario selecciona opcion Soltero/a en campo Estado civil
  And el usuario selecciona opcion Argentina en campo Nacionalidad
  And el usuario selecciona opcion Chaco en campo Provincia
  And el usuario ingresa ciudad Capital en campo Ciudad
  And el usuario ingresa direccion Bv Illia en campo Direccion
  And el usuario ingresa CP 5000 en campo Codigo Postal
  And el usuario presiona boton Enviar
  Then el usuario visualiza informacion registrada

 @CancelarRegistroDatosAntr @Resumen @Cancelar @Automated @Regression
 Scenario: Completar y cancelar registro de datos antropométricos

  When el usuario se encuentra en la seccion Datos Antropométricos
  And el usuario presiona boton agregar
  And el usuario ingresa el valor 100 en campo Peso
  And el usuario ingresa el valor 150 en campo Altura
  And el usuario presiona boton Cancelar del modal
  Then el usuario visualiza que no registraron datos


 @RegistrarDatosAntr @Resumen @Registrar @Automated @Regression
 Scenario: Completar y registrar datos antropométricos

  When el usuario se encuentra en la seccion Datos Antropométricos
  And el usuario presiona boton agregar
  And el usuario ingresa el valor 100 en campo Peso
  And el usuario ingresa el valor 150 en campo Altura
  And el usuario presiona boton Enviar del modal
  Then el usuario visualiza mensaje de datos registrados