@Coverage @Regression @Mika @Cobertura

Feature:Cobertura obra social 
 
  @Smoke @HappyPath @Regression @Coverage @Validation @UI
 Scenario: Carga exitosa de nueva cobertura médica
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Generar orden" en la pagina "home" 
   And el usuario presiona el botón "Cambiar cobertura" en la seccion "Plan medico obligatorio"
   And el usuario presiona el botón "Agregar cobertura" 
   And el usuario selecciona una obra social "OSPE"
   And el usuario ingresa el nombre del plan "OSPe Joven"
   And el usuario ingresa el número de afiliado "27457898522"
   And el usuario presiona el botón "Guardar"
   Then el sistema guarda la cobertura médica correctamente
   And se muestra el mensaje "Cobertura de salud agregada correctamente"
   And el usuario visualiza su cobertura reflejada en la pantalla
   
  @Smoke @Regression @HappyPath @Coverage @Delete @UI @Critical
 Scenario: Eliminacion exitosa de cobertura médica
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Generar orden" en la pagina "home" 
   And el usuario presiona el botón "Cambiar cobertura" en la seccion "Plan medico obligatorio"
   And el usuario presiona el botón "Eliminar" 
   Then se muestra el mensaje "Cobertura de salud eliminada correctamente"
 
 @Smoke @Regression @HappyPath @Coverage @SetDefault @UI
 Scenario: Eleccion exitosa de cobertura médica predeterminada
   Given el usuario es nuevo y completo el triage, se encuentra en la pagina home (https://app.vivibalance.com/t/home)
   When el usuario presiona el botón "Generar orden" en la pagina "home" 
   And el usuario presiona el botón "Cambiar cobertura" en la seccion "Plan medico obligatorio"
   And el usuario presiona el botón "Elegir como predeterminada" 
   Then se muestra el mensaje "Cobertura de salud actualizada correctamente"
   
   @Smoke @HappyPath @Coverage @Search @UI
 Scenario: Búsqueda exitosa de obra social por nombre
   Given el usuario se encuentra en el modal "Seleccione una obra social"
   When el usuario ingresa "Medicus" en el campo de búsqueda
   Then el sistema muestra resultados que coinciden con "Medicus"
  
  @Regression @SadPath @Search @Coverage
 Scenario: Búsqueda fallida de obra social sin resultados
   Given el usuario se encuentra en el selector de obra social
   When el usuario ingresa "XYZ123"
   Then se muestra el mensaje "No se encontraron resultados."
  
  @Regression @Search @UI @HappyPath
Scenario: Limpieza exitosa del campo de búsqueda sin resultados
   Given el usuario realizó una búsqueda sin resultados
   When el usuario presiona el boton "limpieza de texto" 
   Then el sistema vuelve a mostrar la lista completa
  
  @Regression @Search @Performance @HappyPath
Scenario: Busqueda exitosa en dos segundo
   Given el usuario se encuentra en el selector de obra social
   When el usuario ingresa un término de búsqueda "Med"
   Then se muestran resultados en menos de 2 segundos
  