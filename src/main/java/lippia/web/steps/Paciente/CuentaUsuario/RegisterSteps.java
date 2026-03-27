package lippia.web.steps.Paciente.CuentaUsuario;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.CuentaUsuario.RegisterService;

public class RegisterSteps extends PageSteps {

    @And("hago click en el boton page login")
    public void hagoClickEnElBotonPageLogin() {
       RegisterService.clickBotonPageLogin();
    }


    @And("el usuario hace click en el boton acceder")
    public void elUsuarioHaceHagoClickEnElBotonAcceder() {
        RegisterService.clickBotonAcceder();
    }

    @And("el usuario hace click en el boton Registrarte")
    public void elUsuarioHaceClickEnElBotonRegistrarte() {
        RegisterService.clickBotonRegistrar();
    }

    @And("^el usuario setea el campo email con (.*)$")
    public void elUsuarioSeteaElCampoEmailConMail(String mail) {
        RegisterService.setCampoMail(mail);
    }


    @And("^el usuario setea el campo contraseña con (.*)$")
    public void elUsuarioSeteaElCampoContraseñaConPass(String pass) {
        RegisterService.setCampoPass(pass);
    }

    @When("el usuario hace click en el boton Crear Cuenta")
    public void elUsuarioHaceClickEnElBotonCrearCuenta() {
        RegisterService.clickBotonCrearCuenta();
    }

    @Then("el usuario visualiza la home page")
    public void elUsuarioVisualizaLaHomePage() {
        RegisterService.visualizarHomePage();
    }

    @Then("^el usuario visualiza la leyenda (.*)$")
    public void elUsuarioVisualizaLaLeyendaLeyend(String pLeyenda) {
        RegisterService.verificarLeyenda(pLeyenda);
    }
}



