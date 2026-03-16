package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.constants.LoginPacienteconstants;
import lippia.web.services.LoginMedicoService;
import lippia.web.services.LoginPacienteService;

public class LoginPacienteSteps extends PageSteps {
    @Given("me encuentro en la pagina Arche Salud")
    public void meEncuentroEnLaPaginaArcheSalud() {
        LoginPacienteService.navegarWeb();
    }
    @And("^ingreso con el usuario (.*) y contraseña (.*)$")
    public void Login(String usuario, String password) {
        LoginPacienteService.ingresarUsuarioyContraseña(usuario, password);
    }

    @When("^presiono boton Iniciar sesion$")
    public void presionoBotonIniciarSesion() {
        LoginPacienteService.presionarBottonLogin();
    }


    @Then("^visualizo mensaje (.*) de ingreso incorrecto$")
    public void mensajeError(String mensaje) {
    LoginPacienteService.verificarMensajeError(mensaje);
    }

    @Then("visualizo mensajes (.*) de validacion de campos")
    public void visualizoMensajesMensajeDeValidacionDeCampos(String mensajeerror) {
        LoginPacienteService.mensajeErrorValidacion(mensajeerror);
    }
}
