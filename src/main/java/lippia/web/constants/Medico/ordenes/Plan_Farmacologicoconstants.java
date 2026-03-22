package lippia.web.constants.Medico.ordenes;

public class Plan_Farmacologicoconstants {
    public static final String TEXT_VALID_TRIAGE_XPATH ="xpath://p[contains(.,'El paciente ya completó el triage')]";
    public static final String TEXT_REVISAR_TRIAGE_XPATH ="xpath://h3[.//span[contains(text(),'Primer paso - Revisar triage')]]";
    public static final String BUTTON_NEXT_TRIAGE_XPATH ="xpath://button[.//text()[contains(.,'Siguiente')]]";
    public static final String TEXT_EST_CLINICO_XPATH ="xpath://h3[.//span[contains(text(),'Segundo paso - Revisar estudios clínicos')]]";
    public static final String BUTTON_ACEPTAR_TRIAGE_XPATH ="xpath://div[contains(@class,'modal-box')]//h2[contains(.,'Validar información del paciente')]/ancestor::div[contains(@class,'modal-box')]//button[normalize-space()='Aceptar']";
    public static final String CARD_BLOOD_XPATH ="xpath://div[contains(.,'Análisis de Sangre')]";
    public static final String BUTTON_VALIDATE_BLOOD_XPATH ="xpath:(//div[.//h4[normalize-space()='Análisis de Sangre']]//button[normalize-space()='Validar estudio'])[1]";
    public static final String TOAST_FILE_BLOOD_SUCCESS_XPATH ="xpath://div[contains(.,'Estudio validado correctamente')]";
    public static final String CARD_URINE_XPATH ="xpath://div[contains(.,'Análisis de Orina')]";
    public static final String BUTTON_VALIDATE_URINE_XPATH ="xpath:(//div[.//h4[normalize-space()='Análisis de Orina']]//button[normalize-space()='Validar estudio'])[1]";
    public static final String TOAST_FILE_URINE_SUCCESS_XPATH ="xpath://div[contains(.,'Estudio validado correctamente')]";
}
