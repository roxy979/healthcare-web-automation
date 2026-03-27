package lippia.web.services.Medico.MedicalRecord;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Medico.MedicalRecord.Plan_Farmacologicoconstants;
import org.testng.Assert;

public class Plan_FarmacologicoService extends ActionManager {

    /*public static void revisarTriage() {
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
        waitPresence(Plan_Farmacologicoconstants.TEXT_TRIAGE_VALIDADO_XPATH);
        waitPresence(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        Assert.assertTrue(textReal.contains("Segundo paso - Revisar estudios clínicos"),
                "Texto encontrado: " + textReal);

        click(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);

    }

   public static void validarAnalisisSangre() {
       waitVisibility(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
       String textReal = getText(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
       Assert.assertTrue(textReal.contains("Análisis de Sangre"),
               "Texto encontrado: " + textReal);

       click(Plan_Farmacologicoconstants.BUTTON_VALIDATE_BLOOD_XPATH);

       waitVisibility(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
       String textReal1 = getText(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
       Assert.assertTrue(textReal1.contains("Estudio validado correctamente"),
               "Texto encontrado: " + textReal1);
   }*/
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
        waitPresence(Plan_Farmacologicoconstants.TEXT_TRIAGE_VALIDADO_XPATH);
        waitPresence(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);

        String textReal = getText(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        Assert.assertTrue(textReal.contains("Segundo paso - Revisar estudios clínicos"),
                "Texto encontrado: " + textReal);

        click(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);
        click(Plan_Farmacologicoconstants.TEXT_EST_CLINICO_XPATH);

        waitPresence(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
    }

    public static void validarAnalisisSangre() {
        waitVisibility(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.CARD_BLOOD_XPATH);
        Assert.assertTrue(textReal.contains("Análisis de Sangre"),
                "Texto encontrado: " + textReal);

        click(Plan_Farmacologicoconstants.BUTTON_VALIDATE_BLOOD_XPATH);

        waitVisibility(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
        String textReal1 = getText(Plan_Farmacologicoconstants.TOAST_FILE_BLOOD_SUCCESS_XPATH);
        Assert.assertTrue(textReal1.contains("Estudio validado correctamente"),
                "Texto encontrado: " + textReal1);
    }

    public static void validarAnalisisOrina() {
        waitVisibility(Plan_Farmacologicoconstants.CARD_URINE_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.CARD_URINE_XPATH);
        Assert.assertTrue(textReal.contains("Análisis de Orina"),
                "Texto encontrado: " + textReal);

        click(Plan_Farmacologicoconstants.BUTTON_VALIDATE_URINE_XPATH);

        waitVisibility(Plan_Farmacologicoconstants.TOAST_FILE_URINE_SUCCESS_XPATH);
        String textReal1 = getText(Plan_Farmacologicoconstants.TOAST_FILE_URINE_SUCCESS_XPATH);
        Assert.assertTrue(textReal1.contains("Estudio validado correctamente"),
                "Texto encontrado: " + textReal1);
    }
   /* public static void AceptarAnalisis() {
        waitPresence(Plan_Farmacologicoconstants.BUTTON_ACEPTAR_RESULTADOS_XPATH);
        click(Plan_Farmacologicoconstants.BUTTON_ACEPTAR_RESULTADOS_XPATH);
    }*/
   public static void AceptarAnalisis() {
       waitPresence(Plan_Farmacologicoconstants.BUTTON_ACEPTAR_RESULTADOS_XPATH);
       click(Plan_Farmacologicoconstants.BUTTON_ACEPTAR_RESULTADOS_XPATH);

       waitPresence(Plan_Farmacologicoconstants.TEXT_TERCER_PASO_HABILITADO_XPATH);
       String textReal = getText(Plan_Farmacologicoconstants.TEXT_TERCER_PASO_HABILITADO_XPATH);
       Assert.assertTrue(textReal.contains("Tercer paso - Asignar plan farmacológico"),
               "No se habilitó el tercer paso. Texto encontrado: " + textReal);
   }
    public static void asignarPlan() {
        waitPresence(Plan_Farmacologicoconstants.TEXT_ASIG_PLAN_XPATH);
        String textReal = getText(Plan_Farmacologicoconstants.TEXT_ASIG_PLAN_XPATH);
        Assert.assertTrue(textReal.contains("Tercer paso - Asignar plan farmacológico"),
                "Texto encontrado: " + textReal);
        click(Plan_Farmacologicoconstants.TEXT_ASIG_PLAN_XPATH);
    }

    /*public static void seleccionarPlanFarmacologico(String marca, String dosis) {
        String xpathCard = "xpath:" + String.format(
                Plan_Farmacologicoconstants.CARD_MEDICAMENTO_XPATH.replace("xpath:", ""),
                marca,
                dosis
        );

        waitPresence(xpathCard);

        String textoCard = getText(xpathCard);
        Assert.assertTrue(
                textoCard.contains(marca) && textoCard.contains(dosis),
                "No se encontró la card esperada. Texto encontrado: " + textoCard
        );

        click(xpathCard);
    }*/
    public static void seleccionarPlanFarmacologico(String marca, String dosis) {
        String xpathCard = "xpath:" + String.format(
                Plan_Farmacologicoconstants.CARD_MEDICAMENTO_XPATH.replace("xpath:", ""),
                marca,
                dosis
        );

        waitPresence(xpathCard);
        waitVisibility(xpathCard);

        click(xpathCard);
    }
    public static void confirmarAsignacionPlan() {
        waitPresence(Plan_Farmacologicoconstants.BUTTON_ASIGNAR_PLAN_XPATH);
        waitVisibility(Plan_Farmacologicoconstants.BUTTON_ASIGNAR_PLAN_XPATH);
        click(Plan_Farmacologicoconstants.BUTTON_ASIGNAR_PLAN_XPATH);
    }
}
