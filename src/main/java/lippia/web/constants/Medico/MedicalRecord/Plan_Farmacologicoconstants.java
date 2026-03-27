package lippia.web.constants.Medico.MedicalRecord;

public class Plan_Farmacologicoconstants {
    public static final String TEXT_VALID_TRIAGE_XPATH =
            "xpath://p[contains(.,'El paciente ya completó el triage')]";

    public static final String TEXT_REVISAR_TRIAGE_XPATH =
            "xpath://h3[.//span[contains(text(),'Primer paso - Revisar triage')]]";

    public static final String BUTTON_NEXT_TRIAGE_XPATH =
            "xpath://button[.//text()[contains(.,'Siguiente')]]";

    public static final String BUTTON_ACEPTAR_TRIAGE_XPATH =
            "xpath://div[contains(@class,'modal-box')]//h2[contains(.,'Validar información del paciente')]/ancestor::div[contains(@class,'modal-box')]//button[normalize-space()='Aceptar']";

    public static final String TEXT_TRIAGE_VALIDADO_XPATH =
            "xpath://div[.//p[normalize-space()='Actualización']]//p[contains(.,'El triage fue validado por el profesional')]";

    public static final String TEXT_EST_CLINICO_XPATH =
            "xpath://button[@aria-controls='accordion-content-medical-studies']";

    public static final String CARD_BLOOD_XPATH =
            "xpath://h4[normalize-space()='Análisis de Sangre']";

    public static final String BUTTON_VALIDATE_BLOOD_XPATH =
            "xpath://h4[normalize-space()='Análisis de Sangre']/ancestor::div[contains(@class,'rounded-lg')][1]//button[contains(.,'Validar estudio')]";

    public static final String TOAST_FILE_BLOOD_SUCCESS_XPATH =
            "xpath://div[contains(.,'Estudio validado correctamente')]";

    public static final String CARD_URINE_XPATH =
            "xpath://h4[normalize-space()='Análisis de Orina']";

    public static final String BUTTON_VALIDATE_URINE_XPATH =
            "xpath://h4[normalize-space()='Análisis de Orina']/ancestor::div[contains(@class,'rounded-lg')][1]//button[contains(.,'Validar estudio')]";

    public static final String TOAST_FILE_URINE_SUCCESS_XPATH =
            "xpath://div[contains(.,'Estudio validado correctamente')]";

    public static final String BUTTON_ACEPTAR_RESULTADOS_XPATH ="xpath://*[@id=\"accordion-content-medical-studies\"]/div/div[3]/div[2]/button[2]";
    public static final String TEXT_TERCER_PASO_HABILITADO_XPATH =
            "xpath://h3[contains(normalize-space(),'Tercer paso - Asignar plan farmacológico')]";
    public static final String TEXT_ASIG_PLAN_XPATH ="xpath://h3[.//span[contains(text(),'Tercer paso - Asignar plan farmacológico')]]";
    public static final String CARD_MEDICAMENTO_XPATH =
            "xpath://div[contains(@class,'bg-white') and contains(@class,'cursor-pointer') and contains(@class,'rounded-xl')]" +
                    "[.//h3[contains(normalize-space(),'%s')]]" +
                    "[.//p[contains(normalize-space(),'%s')]]";
    public static final String BUTTON_ASIGNAR_PLAN_XPATH =
            "xpath://button[normalize-space()='Asignar plan']";
}
