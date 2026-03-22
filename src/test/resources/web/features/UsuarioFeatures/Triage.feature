@Triage
Feature: Triage

  Background:
    Given me encuentro en la pagina Arche Salud
    And hago click en el boton Registrarte
    And seteo el campo email con <mail>
    And seteo el campo password con <pass>
    And hago click en el boton Crear Cuenta
    And visualizo la home page

  @TriageCompletoUsuario @toBeAutomated @Tobias
    Scenario: Completo el triage exitosamente
      And hago click en el boton Triage
      And
      And
      And
      And
      And