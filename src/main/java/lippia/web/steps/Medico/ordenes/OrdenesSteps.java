package lippia.web.steps.Medico.ordenes;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Then;
import lippia.web.services.Medico.ordenes.OrdenesService;

public class OrdenesSteps extends PageSteps {

    @Then("visualizo que no existen ordenes registradas")
    public void pageOrdenes() {
        OrdenesService.pageOrdenes();
    }

    @Then("visualizo que existen ordenes registradas")
    public void visualizoQueExistenOrdenesRegistradas() {
        OrdenesService.OrdenesRegistradas();
    }
}
