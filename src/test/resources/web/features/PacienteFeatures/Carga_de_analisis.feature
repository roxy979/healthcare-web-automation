@Carga_de_analisis @Mika

Feature: Cargá estudios médicos

Background: 
  Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
 
 @Smoke @Happypath @Regression @Candidate
 Scenario Outline: Carga exitosas de estudios medicos
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion <seccion>
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo <extension> "valido"
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje "Estudio guardado correctamente" 
   And se muestra el botón "Ver último archivo"

  Examples:
   | seccion		          | extension  |
   | Análisis de orina    | png        |
   | Análisis de sangre   | pdf        |
   
 @Regression @Sadpath @FileContent 
 Scenario Outline: Carga fallida de estudios medicos por <motivo>
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion <seccion>
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo <extension> "invalido" 
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje de error <mensaje> 

 Examples:
   | seccion		          | extension  | motivo               | mensaje                                                                                                                                                                                           | 
   | Análisis de orina    | pdf        | plano arquitectura   | El documento adjunto es un plano eléctrico/arquitectónico, no un informe de laboratorio. No incluye información de paciente, resultados de análisis ni estudios compatibles con muestras de orina.|
   | Análisis de sangre   | png        | imagen de orina      | El documento es un análisis de orina, no incluye los estudios principales solicitados que son análisis compatibles con muestras de sangre.                                                        |
   | Análisis de sangre   | word 	     | formato no permitido | No se pudo validar el archivo. Intente nuevamente.																																				                                                                        |
	
@Regression @Sadpath @Validation @Upload @FileSize
 Scenario: Carga fallida de estudios medicos por archivo de análisis mayor a 5 MB
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion "Analisis de Sangre"
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo  "archivo mayor a 5MB"
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje de error "El tamaño máximo por archivo es de 5MB" 
   
 @Regression @Sadpath @FileLimit @Validation @Upload
  Scenario: Carga fallida de estudios por superar la cantidad máxima de archivos permitidos
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion "Analisis de orina"
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta dos archivo  "dos archivos png"
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje de error "El número máximo de archivos es 1" 
   
  @Regression @SadPath @Upload @Validation @DateValidation
  Scenario: Carga fallida de estudio con fecha mayor a 90 días 
   When el usuario presiona el botón "Cargar resultados" 
   And el usuario selecciona la sección "Análisis de orina" 
   And el usuario adjunta un archivo válido de análisis de orina con fecha del año 2023 
   And el usuario presiona el botón "Guardar"
   Then el sistema debería rechazar el archivo por superar los 90 días de vigencia 
   And se muestra el mensaje de error "El estudio supera los 90 días de vigencia"
  
 @Regression @HappyPath @IA @Fecha   
    Scenario: Detección exitosa de fecha del análisis
     When el usuario presiona el botón "Cargar resultados" 
     And el usuario selecciona un archivo de análisis con una fecha visible
     And el sistema procesa el archivo mediante IA
     Then el sistema detecta automáticamente la fecha del análisis
     And la fecha detectada se muestra en el campo correspondiente
     And se muestra el mensaje "Estudio guardado correctamente" 
     
    @Regression @HappyPath @IA @Fecha  
    Scenario: Fecha detectada inválida (fecha futura)
     When el usuario presiona el botón "Cargar resultados" 
     And el usuario selecciona un archivo de análisis con una fecha futura
     And el sistema procesa el archivo mediante IA
     Then el sistema detecta la fecha
     But la fecha es inválida
     And se muestra el mensaje "La fecha ingresada no es válida"
     And el usuario debe corregir la fecha para continuar
  