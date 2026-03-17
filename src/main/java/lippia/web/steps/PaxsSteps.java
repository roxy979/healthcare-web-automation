package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.HomeService;
import lippia.web.services.PaxsService;

public class PaxsSteps extends PageSteps {
    @Then("verifico que estoy en la homepage del medico")
    public void HomepageDoctor() {
        PaxsService.HomePageDoctor();
}

    @When("^ingreso con el nombre (.*) del paciente$")
    public void ingresoConElNombreNombreDelPaciente(String nombre) {
        PaxsService.buscarpaciente(nombre);
    }

    @And("presiono boton")
    public void clickExpediente() {
        PaxsService.presionarBotonExpediente();
    }

}
