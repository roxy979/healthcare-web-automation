package lippia.web.steps.Paciente;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.TriageService;

public class SuscripcionSteps extends PageSteps {
    @And("hago click en el boton Triage")
    public void hagoClickEnElBotonTriage() {
        TriageService.clickBotonEmpezar();
    }

    @When("el usuario visualiza la pagina de primera consulta")
    public void elUsuarioVisualizaLaPaginaDePrimeraConsulta() {

    }
}
