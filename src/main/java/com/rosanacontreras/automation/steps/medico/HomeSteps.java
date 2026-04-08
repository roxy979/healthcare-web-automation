package com.rosanacontreras.automation.steps.medico;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import com.rosanacontreras.automation.services.medico.HomeService;

public class HomeSteps extends PageSteps {
    @Then("el usuario verifica que esta en la homepage")
    public void verificoQueEstoyEnLaHomepage(){
        HomeService.verificarHomePage();
    }
    @And("el usuario realiza click en boton Cargar Resultados")
    public void BotonCargarResultados() {
        HomeService.clickCargarEstudiosMedicos();
    }
}
