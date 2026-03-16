@Carga_de_analisis
Feature: Cargá estudios médicos
 @Smoke @Happypath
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
   
 Scenario Outline: Carga fallida de estudios medicos por <motivo>
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
   And el usuario presiona el botón "Cargar resultados" en la seccion <seccion>
   And el usuario selecciona una fecha del calendario 
   And el usuario presiona el botón "Subir archivo"
   And el usuario adjunta un archivo <extension> "invalido" 
   And el usuario presiona el botón "Guardar" 
   Then se muestra el mensaje de error <mensaje> 






   Scenario: Carga fallida de estudios medicos por archivo de análisis mayor a 5 MB
  Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
  When el usuario presiona el botón "Cargar resultados" en la pagina "home" 
  And el usuario presiona el botón "Cargar resultados" en la seccion <seccion>
  And el usuario selecciona una fecha del calendario 
  And el usuario presiona el botón "Subir archivo"
  And el usuario adjunta un archivo  "archivo mayor a 5MB"
  And el usuario presiona el botón "Guardar" 
  Then se muestra el mensaje de error "El tamaño máximo por archivo es de 5MB" 