package com.rosanacontreras.automation.steps.medico;

import com.crowdar.core.PageSteps;
import com.rosanacontreras.automation.services.medico.LoginMedicoService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginMedicoSteps extends PageSteps {
    @Given("el usuario se encuentra en la pagina de ingreso medico")
    public void meEncuentroEnLaPaginaDeIngresoMedico() {
        LoginMedicoService.navegarWeb2();
    }
    @And("^el usuario ingresa con credenciales de usuario (.*) y contraseña (.*)$")
    public void ingresoConCredencialesDeUsuarioUsuarioYContraseñaPassword(String usuario,String password) {
        LoginMedicoService.ingresocredencialesMedico(usuario, password);
    }
    @When("el usuario presiona boton de Iniciar sesion")
    public void presionoBotonDeIniciarSesion() {
        LoginMedicoService.presionarBottonLoginMedico();
    }
    @Then("^el usuario visualiza mensaje (.*) de error de ingreso$")
    public void mensajeDeErrorDeIngreso(String mensajeerror) {
        LoginMedicoService.mensajeErrormedico(mensajeerror);
    }
    @Then("^el usuario visualiza mensajes (.*) de validacion$")
    public void visualizoMensajesMensajeDeValidacion(String mensajeerror) {
        LoginMedicoService.mensajeErrorValidacion(mensajeerror);
    }
}
