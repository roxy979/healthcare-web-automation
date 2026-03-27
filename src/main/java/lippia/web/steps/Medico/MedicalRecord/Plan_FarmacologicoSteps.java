package lippia.web.steps.Medico.MedicalRecord;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import lippia.web.services.Medico.MedicalRecord.Plan_FarmacologicoService;

public class Plan_FarmacologicoSteps extends PageSteps {

    @And("el usuario presiona boton para revisar triage")
    public void presionoBotonParaRevisarTriage() {

        Plan_FarmacologicoService.revisarTriage();
    }

    @And("el usuario aprueba el triage")
    public void aprueboElTriage() {
        Plan_FarmacologicoService.TriageSiguiente();
    }

    @And("el usuario presiona boton para revisar estudios clinicos")
    public void presionoBotonParaRevisarEstudiosClinicos() {
        Plan_FarmacologicoService.revisarEstudiosClinicos();
    }

    @And("el usuario valida el estudio de analisis de sangre")
    public void validoElEstudioDeAnalisisDeSangre() {
        Plan_FarmacologicoService.validarAnalisisSangre();
    }

    @And("el usuario valida el estudio de analisis de orina")
    public void validoElEstudioDeAnalisisDeOrina() {
        Plan_FarmacologicoService.validarAnalisisOrina();
    }
    @And("el usuario aprueba los estudios clinicos")
    public void aprueboLosEstudiosClinicos() {
        Plan_FarmacologicoService.AceptarAnalisis();
    }
    @And("^el usuario asigna plan farmacologico (.*) con dosis (.*)$")
    public void elUsuarioAsignaPlanFarmacologicoConDosis(String marca, String dosis) {
        Plan_FarmacologicoService.asignarPlan();
        Plan_FarmacologicoService.seleccionarPlanFarmacologico(marca, dosis);
    }
    @And("el usuario confirma la asignacion del plan farmacologico")
    public void elUsuarioConfirmaLaAsignacionDelPlanFarmacologico() {
        Plan_FarmacologicoService.confirmarAsignacionPlan();
    }
}
