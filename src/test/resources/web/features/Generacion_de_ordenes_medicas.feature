@Ordenes @Medicas @Regression @Mika
Feature: Generación de órdenes médicas utilizando
 @Smoke @HappyPath 
 Scenario Outline: Generacion exitosa de orden médica utilizando cobertura personal
   Given el usuario se encuentra en la pantalla "Generá tus órdenes médicas"
    And tiene una cobertura médica activa
    When el usuario selecciona <tipo_de_analisis>
    And hace clic en "Ver orden médica"
    Then se abre una nueva pestaña del navegador
    And la orden médica se muestra en formato PDF

    Examples:
      | tipo_de_analisis     |
      | Análisis de sangre   |
      | Análisis de orina    |
      
 @HappyPath @Smoke
 Scenario Outline: Generacion exitosa de orden médica utilizando cobertura predeterminada
  Given el usuario se encuentra en la pantalla "Generá tus órdenes médicas"
  And no tiene una cobertura médica activa
  When el usuario selecciona <tipo_de_analisis>
  And hace clic en "Ver orden médica"
  Then el sistema asigna la cobertura "Plan Medico Obligatorio(PMO)"
  And se abre una nueva pestaña del navegador
  And la orden médica se muestra en formato PDF
	  
    Examples:
      | tipo_de_analisis     |
      | Análisis de sangre   |
      | Análisis de orina    |