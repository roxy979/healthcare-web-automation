@Carga_de_analisis
Feature: Cargá estudios médicos
 @Smoke @Happypath @Regression 
 Scenario Outline: Carga exitosas de estudios medicos
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario hace click "Cargar resultados" en la seccion <seccion>
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo <extension> "valido"
   And el usuario hace click en "Guardar" 
   Then se muestra el mensaje "Estudio guardado correctamente" 
   And se muestra el botón "Ver último archivo"
  
  Examples:
   | seccion		          | extension  |
   | Análisis de orina    | png        |
   | Análisis de sangre   | pdf        |
   
 @Regression @Sadpath  
 Scenario Outline: Carga fallida de estudios medicos por <motivo>
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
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
	
@Regression @Sadpath
 Scenario: Carga fallida de estudios medicos por archivo de análisis mayor a 5 MB
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion <seccion>
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo  "archivo mayor a 5MB"
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje de error "El tamaño máximo por archivo es de 5MB" 
  
Scenario Outline: Despliegue exitoso de las secciones de informacion 
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona para desplegar la seccion de informacion  <seccion>
   Then se muestra el mensaje con la informacion <mensaje_informativo> 
  
  Examples:
   | seccion		                         | mensaje_informativo                                                                                                                                                                                                                                                                               |
   | ¿Qué estudios necesito?             | Para diseñar un programa realmente personalizado y seguro, necesitamos que nos compartas un análisis de sangre completo y un análisis de orina completo. Si aún no los tenés, te generamos la orden para que puedas realizarlos fácilmente.                                                       |
   | ¿Por qué me piden estos estudios?   | Los análisis de sangre y orina brindan información clave sobre tu metabolismo, función renal, hígado, niveles hormonales y otros indicadores de salud. Con estos datos, nuestro equipo médico puede crear un programa realmente adaptado a tu cuerpo, asegurando resultados seguros y efectivos.  |
   | ¿Qué resultados tienen validez?     | Aceptamos estudios realizados dentro de los últimos 3 meses (90 días). Si ya te hiciste los análisis recientemente, podés cargarlos directamente en la plataforma. Si no los tenés o están vencidos, te generamos la orden médica en el momento para que los puedas hacer cuando te quede cómodo. |