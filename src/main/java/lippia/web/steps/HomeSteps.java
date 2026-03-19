package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.HomeService;

public class HomeSteps extends PageSteps {
    @Then("verifico que estoy en la homepage")
    public void verificoQueEstoyEnLaHomepage(){
        HomeService.verificarHomePage();
    }
    @And("realizo click en boton Cargar Resultados")
    public void BotonCargarResultados() {
        HomeService.clickCargarEstudiosMedicos();
    }


}
