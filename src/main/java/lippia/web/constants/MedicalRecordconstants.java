package lippia.web.constants;

public class MedicalRecordconstants {
    public static final String TITLE_EXPEDIENTE_XPATH ="xpath://*[contains(text(),'Expediente')]";
    public static final String TITLE_INF_PERSONAL_XPATH ="xpath://*[contains(text(),'Información Personal')]";
    public static final String EDIT_BUTTON_XPATH ="xpath://button[.//*[name()='path' and contains(@d,'M18.5')]]";
    public static final String SELECT_GENERO_XPATH ="xpath://select[@name='gender']";
    public static final String SELECT_GENERO_OPCION_XPATH ="xpath://select[@name='gender']/option[normalize-space()='%s']";
    public static final String SELECT_SEX_XPATH ="xpath://select[@name='sex']";
    public static final String SELECT_FACTOR_XPATH ="xpath://select[@name='factorRh']";
    public static final String SELECT_FACTOR_OPCION_XPATH ="xpath://select[@name='factorRh']/option[normalize-space()='%s']";
    public static final String INPUT_DNI_XPATH ="xpath://input[@name='nationalId']";
    public static final String INPUT_FECHANAC_XPATH ="xpath://input[@name='birthdate']";
    public static final String SELECT_ESTCIVIL_XPATH ="xpath://select[@name='maritalStatus']";
    public static final String SELECT_NATIONALITY_XPATH ="xpath://select[@name='nationality']";
    public static final String SELECT_STATE_XPATH ="xpath://select[@name='state']";
    public static final String INPUT_CITY_XPATH ="xpath://input[@name='city']";
    public static final String INPUT_ADDRESS_XPATH ="xpath://input[@name='address']";
    public static final String INPUT_POSTAL_CODE_XPATH ="xpath://input[@name='postalCode']";
    public static final String BUTTON_INFOPERS_ENVIAR_XPATH ="xpath://input[@name='nationalId']/ancestor::form//button[@type='submit']";
    public static final String TOAST_SUCCESS_XPATH = "xpath://div[contains(.,'Resumen actualizado')]";
    public static final String BUTTON_INFOPERS_CANCELAR_XPATH ="xpath://input[@name='nationalId']/ancestor::form//button[@type='button' and normalize-space()='Cancelar']";
    public static final String TITLE_SECC_DATOS_XPATH ="xpath://*[contains(text(),'Datos Antropométricos')]";
    public static final String ADD_BUTTON_XPATH = "xpath://h3[contains(.,'Datos Antropométricos')]/ancestor::div[contains(@class,'justify-between')]//button";
    public static final String INPUT_PESO_XPATH ="xpath://input[@name='weight']";
    public static final String INPUT_ALTURA_XPATH ="xpath://input[@name='height']";
    public static final String BUTTON_DATOS_SEND_XPATH ="xpath://input[@name='weight']/ancestor::form//button[@type='submit']";
    public static final String BUTTON_DATOS_CANCELAR_XPATH ="xpath://input[@name='weight']/ancestor::form//button[@type='button' and normalize-space()='Cancelar']";
    public static final String TOAST_IA_SUCCESS_XPATH = "xpath://div[contains(.,'Información antropométrica creada')]";
    public static final String MODAL_ANTROPOMETRICO_XPATH = "xpath://div[contains(@class,'modal') and contains(., 'Crear datos antropométricos')]";
    public static final String BUTTON_PLANFARMAC_XPATH = "xpath://button[.//span[text()='Plan farmacológico']]";
    public static final String REVISAR_TRIAGUE_XPATH ="xpath://h3[.//span[contains(text(),'Primer paso - Revisar triage')]]";
    public static final String BUTTON_ORDENES_XPATH = "xpath://button[.//span[text()='Órdenes']]";

}
