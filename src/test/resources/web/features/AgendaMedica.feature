@AgendaMedica @ToBeAutomated
Feature:Agenda

  Scenario: Eliminar Horario

    Given me encuentro en la pagina de ingreso medico de Arche Salud
    And ingreso con credenciales de usuario rsw0tbn56x@lnovic.com y contraseña Crowdar*2026
    And presiono boton de Iniciar sesion
    And verifico que estoy en la homepage del medico
    When realizo click en el boton Configurar horarios
    And presiono icono Eliminar
    And presiono boton Aceptar
    Then verifico que se elimino horario











