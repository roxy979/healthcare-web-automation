@Triage
Feature: Triage

  Background:
    Given me encuentro en la pagina Arche Salud
    And hago click boton acceder
    And hago click en el boton Registrarte
    And seteo el campo email con ArcheSaludTest@gmail.com
    And seteo el campo contraseña con 12345678@
    And hago click en el boton Crear Cuenta
    And visualizo la home page

  @TriageExitoso @toBeAutomated @Tobias
  Scenario Outline: Completo el triage exitosamente
    And hago click en el boton Triage
    And hago click en el boton continuar
    And seteo el campo altura con <altura>
    And seteo el campo peso con <peso>
    And hago click en el boton continuarr
    And visualizo la pregunta "¿En que provincia vivis?"
    And selecciono la provincia <provincia>
    And hago click en el boton siguiente
    And visualizo la pregunta "¿Qué sexo te asignaron al nacer?"
    And selecciono el sexo <Sexo>
    And hago click en el boton siguiente
    And hago click en el boton continuar
    And visualizo la pregunta "¿Te diagnosticaron con alguna de estas condiciones?"
    And selecciono la condicion <condicion>
    And hago click en el boton siguiente
    And visualizo la pregunta "¿Le han diagnosticado alguna condición de salud mental?"
    And selecciono la condicion <condicion_mental>
    And hago click en el boton siguiente
    And visualizo el la leyenda "Tu perfil es apto para el programa"
    When hago click boton en ver proyeccion
    Then visualizo la proyeccion
    And hago click en el boton Comenzar
    Examples:
      | peso | altura | provincia | Sexo      | condicion                       | condicion_mental |
      | 120  | 150    | CABA      | Masculino | No,no me diagnosticaron ninguna | No               |
