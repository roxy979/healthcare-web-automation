package lippia.web.steps.ordenes;

import com.crowdar.core.PageSteps;
import cucumber.api.java8.Pl;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lippia.web.services.MedicalRecordService;
import lippia.web.services.ordenes.OrdenesService;
import lippia.web.services.ordenes.Plan_FarmacologicoService;

public class Plan_FarmacologicoSteps extends PageSteps {

    @And("presiono boton para revisar triage")
    public void presionoBotonParaRevisarTriage() {
        Plan_FarmacologicoService.revisarTriage();
    }

    @And("apruebo el triage")
    public void aprueboElTriage() {
        Plan_FarmacologicoService.TriageSiguiente();
    }

    @And("presiono boton para revisar estudios clinicos")
    public void presionoBotonParaRevisarEstudiosClinicos() {
        Plan_FarmacologicoService.revisarEstudiosClinicos();
    }

    @And("valido el estudio de analisis de sangre")
    public void validoElEstudioDeAnalisisDeSangre() {
        Plan_FarmacologicoService.validarAnalisisSangre();
    }

    @And("valido el estudio de analisis de orina")
    public void validoElEstudioDeAnalisisDeOrina() {
        Plan_FarmacologicoService.validarAnalisisOrina();
    }

    @And("apruebo los estudios clinicos")
    public void aprueboLosEstudiosClinicos() {
        Plan_FarmacologicoService.AceptarAnalisis();
    }
}
