Feature: Onboarding de Balance

  @Onboarding @Exploratorio @regression @claudia 
  
  Scenario: Visualizar correctamente la página de onboarding
    Given que el usuario accede a la página de onboarding en el entorno de staging
    When la página termina de cargar
    Then debería ver la barra superior con el mensaje sobre la primera consulta gratis
    And debería ver la sección principal con el título "Pérdida de peso diseñada para vos"
    And debería ver el botón "Comenzá tu evaluación gratis" junto al botón "Cómo funciona"
    And debería ver el bloque de banners sobre "Perdé peso a tu manera" y "Mirá cuánto peso podés perder"
    And debería ver la sección de "Nuestros tratamientos" con el texto "Ciencia real, resultados probados."
    And debería ver el texto que indica que con el programa integral de balance se puede perder entre 15–20% del peso
    And debería ver el control "Selecciona tu peso actual" con un valor inicial en kg
    And debería ver el texto "Peso que podrías perder" con un valor calculado
    And debería ver el botón "Comenzá tu tratamiento"
    And debería ver la sección "El plan que se adapta a tu ritmo"
    And debería ver el paso 1 "Ver si sos apto" con un botón "Comenzar evaluación gratis"
    And deberá ver el paso 2 "Agendá tu cita con el médico"
    And deberá ver el paso 3 "Cargá tus estudios"
    And deberá ver el paso 4 "Recibí tu tratamiento en casa"
    And debería ver la sección "Historias reales, testimonios reales" con testimonios de usuarios
    And debería ver la sección "Los beneficios de tu suscripción" con la lista de beneficios
    And debería ver el bloque "Tu mejor versión empieza acá" con la etiqueta de oferta
    And debería ver el botón "Ver si soy apto"
    And debería ver los links legales al pie (Términos y condiciones, Políticas de privacidad, Consentimiento informado, Leer más)