package lippia.web.services.ordenes;

import com.crowdar.core.actions.ActionManager;
import io.cucumber.java8.Pl;
import lippia.web.constants.MedicalRecordconstants;
import lippia.web.constants.ordenes.Ordenesconstants;
import lippia.web.constants.ordenes.Plan_Farmacologicoconstants;
import org.testng.Assert;

public class Plan_FarmacologicoService extends ActionManager {

    public static void revisarTriage() {
        waitPresence(Plan_Farmacologicoconstants.TEXT_VALID_TRIAGE_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.TEXT_VALID_TRIAGE_XPATH);
        Assert.assertTrue(textReal.contains("El paciente ya completó el triage"),
                "Texto encontrado: " + textReal
        );
        waitPresence(Plan_Farmacologicoconstants.TEXT_REVISAR_TRIAGE_XPATH);
        String textReal1 = getText(Plan_Farmacologicoconstants.TEXT_REVISAR_TRIAGE_XPATH);
        Assert.assertTrue(textReal1.contains("Primer paso - Revisar triage"),
                "Texto encontrado: " + textReal1
        );
        click(Plan_Farmacologicoconstants.TEXT_REVISAR_TRIAGE_XPATH);
    }
    public static void TriageSiguiente() {
        click(Plan_Farmacologicoconstants.BUTTON_NEXT_TRIAGE_XPATH);
        click(Plan_Farmacologicoconstants.BUTTON_ACEPTAR_TRIAGE_XPATH);
    }
    public static void revisarEstudiosClinicos() {
        waitPresence(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        Assert.assertTrue(textReal.contains("Segundo paso - Revisar estudios clínicos"),
                "Texto encontrado: " + textReal);
        click(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
    }
    public static void validarAnalisisSangre() {
        waitPresence(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
        Assert.assertTrue(textReal.contains("Análisis de Sangre"),
                "Texto encontrado: " + textReal);
        click(Plan_Farmacologicoconstants.BUTTON_VALIDATE_BLOOD_XPATH);
        waitPresence(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
        String textReal1 = getText(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
        Assert.assertTrue(textReal1.contains("Estudio validado correctamente"),
                "Texto encontrado: " + textReal1);
    }
    public static void validarAnalisisOrina() {
        waitPresence(Plan_Farmacologicoconstants.CARD_URINE_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.CARD_URINE_XPATH);
        Assert.assertTrue(textReal.contains("Análisis de Orina"),
                "Texto encontrado: " + textReal);
        click(Plan_Farmacologicoconstants.BUTTON_VALIDATE_URINE_XPATH);
        waitPresence(Plan_Farmacologicoconstants.TOAST_FILE_URINE_SUCCESS_XPATH);
        String textReal1 = getText(Plan_Farmacologicoconstants.TOAST_FILE_URINE_SUCCESS_XPATH);
        Assert.assertTrue(textReal1.contains("Estudio validado correctamente"),
                "Texto encontrado: " + textReal1);
    }
    public static void AceptarAnalisis() {
        click(Plan_Farmacologicoconstants.TOAST_FILE_URINE_SUCCESS_XPATH);

    }

}
