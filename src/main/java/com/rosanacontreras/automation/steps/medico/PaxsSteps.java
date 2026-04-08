package com.rosanacontreras.automation.steps.medico;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.rosanacontreras.automation.services.medico.PaxsService;

public class PaxsSteps extends PageSteps {
    @Then("el usuario verifica que esta en la homepage del medico")
    public void HomepageDoctor() {
        PaxsService.HomePageDoctor();
}
    @When("^el usuario ingresa con el nombre (.*) del paciente$")
    public void ingresoConElNombreNombreDelPaciente(String nombre) {
        PaxsService.buscarpaciente(nombre);
    }
    @And("el usuario presiona boton")
    public void clickExpediente() {
        PaxsService.presionarBotonExpediente();
    }

    @Then("el usuario visualiza que no existe el paciente ingresado")
    public void PacienteInexistente() {
        PaxsService.pacienteInexistente();
    }
}
