package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Then;
import lippia.web.services.ExpedienteService;

public class ExpedienteSteps extends PageSteps {

    @Then("visualizo pagina de Expediente del paciente")
    public void pageExpedienteClinico() {
        ExpedienteService.pageExpedienteClinico();
    }

}
