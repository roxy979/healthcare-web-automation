package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.constants.LoginMedicoconstants;
import lippia.web.services.LoginMedicoService;
import lippia.web.services.LoginPacienteService;

public class LoginMedicoSteps extends PageSteps {
    @Given("me encuentro en la pagina de ingreso medico de Arche Salud")
    public void meEncuentroEnLaPaginaDeIngresoMedicoDeArcheSalud() {
        LoginMedicoService.navegarWeb2();
    }

    @And("^ingreso con credenciales de usuario (.*) y contraseña (.*)$")
    public void ingresoConCredencialesDeUsuarioUsuarioYContraseñaPassword(String usuario,String password) {
        LoginMedicoService.ingresocredencialesMedico(usuario, password);
    }

    @When("presiono boton de Iniciar sesion")
    public void presionoBotonDeIniciarSesion() {
        LoginMedicoService.presionarBottonLoginMedico();
    }

    @Then("^visualizo mensaje (.*) de error de ingreso$")
    public void mensajeDeErrorDeIngreso(String mensajeerror) {
        LoginMedicoService.mensajeErrormedico(mensajeerror);
    }

    @Then("^visualizo mensajes (.*) de validacion$")
    public void visualizoMensajesMensajeDeValidacion(String mensajeerror) {
        LoginMedicoService.mensajeErrorValidacion(mensajeerror);
    }
}
