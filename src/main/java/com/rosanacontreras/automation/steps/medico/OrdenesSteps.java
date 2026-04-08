package com.rosanacontreras.automation.steps.medico;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Then;
import com.rosanacontreras.automation.services.medico.OrdenesService;

public class OrdenesSteps extends PageSteps {

    @Then("el usuario visualiza que no existen ordenes registradas")
    public void pageOrdenes() {
        OrdenesService.pageOrdenes();
    }
    @Then("el usuario visualiza que existen ordenes registradas")
    public void visualizoQueExistenOrdenesRegistradas() {
        OrdenesService.OrdenesRegistradas();
    }
}
