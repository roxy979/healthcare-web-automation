package com.rosanacontreras.automation.steps.paciente;

import com.crowdar.core.PageSteps;
import com.rosanacontreras.automation.services.paciente.LoginPacienteService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginPacienteSteps extends PageSteps {
    @Given("el usuario se encuentra en la pagina healthy")
    public void meEncuentroEnLaPaginahealthy() {
        LoginPacienteService.navegarWeb();
    }
    @And("^el usuario ingresa con el usuario (.*) y contraseña (.*)$")
    public void Login(String usuario, String password) {
        LoginPacienteService.ingresarUsuarioyContraseña(usuario, password);
    }
    @When("^el usuario presiona boton Iniciar sesion$")
    public void presionoBotonIniciarSesion() {
        LoginPacienteService.presionarBottonLogin();
    }
    @Then("^el usuario visualiza mensaje (.*) de ingreso incorrecto$")
    public void mensajeError(String mensaje) {
        LoginPacienteService.verificarMensajeError(mensaje);
    }
    @Then("^el usuario visualiza mensajes (.*) de validacion de campos$")
    public void visualizoMensajesMensajeDeValidacionDeCampos(String mensajeerror) {
        LoginPacienteService.mensajeErrorValidacion(mensajeerror);
    }
}
