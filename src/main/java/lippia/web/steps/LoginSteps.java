package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.LoginService;

public class LoginSteps extends PageSteps {
    @Given("me encuentro en la pagina Arche Salud")
    public void meEncuentroEnLaPaginaArcheSalud() {
        LoginService.navegarWeb();
    }


    @And("^ingreso con el usuario (.*) y contraseña (.*)$")
    public void Login(String usuario, String password) {
        LoginService.ingresarUsuarioyContraseña(usuario, password);
    }

    @When("^presiono boton Iniciar sesion$")
    public void presionoBotonIniciarSesion() {
        LoginService.presionarBottonLogin();
    }

    @Then("^visualizo mensaje (.*) de ingreso incorrecto$")
    public void mensajeError(String mensaje) {
    LoginService.verificarMensajeError(mensaje);
    }

    @Given("me encuentro en la pagina de ingreso medico de Arche Salud")
    public void meEncuentroEnLaPaginaDeIngresoMedicoDeArcheSalud() {
        LoginService.navegarWeb2();
    }
}
