package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.LoginService;
public class LoginSteps extends PageSteps {

    @Given("me encuentro en la pagina de Saucedemo")
    public void meEncuentroEnLaPaginaDeSaucedemo()
    {
        LoginService.navegarWeb();
    }
    @And("^ingreso con el usuario (.*) y la password (.*)$")
    public void Login(String usuario, String password) {
        LoginService.completarUsuarioyContraseña(usuario,password);
    }
    @When("^presiono boton login$")
    public void click()
    {
        LoginService.clickBotonLogin();
    }
    @Then("^visualizo el mensaje (.*) de ingreso incorrecto$")
    public void mensajeError(String mensaje)
    {
        LoginService.verificarMensajeError(mensaje);
    }
}
