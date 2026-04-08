package com.rosanacontreras.automation.constants.medico;

public class PaxsConstants {
    public static final String TITLE_PAGE_MEDICO_XPATH = "xpath://h1[normalize-space()='Pacientes']";
    public static final String INPUT_PACIENTE_XPATH = "xpath://input[@placeholder='Buscar paciente']";
    public static final String BUTTON_EXPEDIENTE_XPATH = "xpath://table//tbody//tr[1]//td[last()]//button[2]";
    public static final String TABLE_HEADER_PACIENTE_XPATH =
            "xpath://th[contains(normalize-space(),'Paciente')]";
    public static final String FILA_PACIENTE_XPATH =
            "xpath://table//tbody/tr";
}
