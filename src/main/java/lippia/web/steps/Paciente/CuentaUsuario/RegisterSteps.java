package lippia.web.steps.Paciente.CuentaUsuario;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.CuentaUsuario.RegisterService;

public class RegisterSteps extends PageSteps {

    @And("hago click en el boton page login")
    public void hagoClickEnElBotonPageLogin() {
       RegisterService.clickBotonPageLogin();
    }

    @And("^seteo el campo email con (.*)$")
    public void seteoElCampoEmailConMail(String mail) {
        RegisterService.setCampoMail(mail);
    }

    @And("^seteo el campo password con (.*)$")
    public void seteoElCampoPasswordConPass(String pass) {
       RegisterService.setCampoPass(pass);
    }

    @When("hago click en el boton Crear Cuenta")
    public void hagoClickEnElBotonCrearCuenta() {
       RegisterService.clickBotonCrearCuenta();
    }

    @And("hago click en el boton Registrarte")
    public void hagoClickEnElBotonRegistrarte() {
       RegisterService.clickBotonRegistrar();
    }



    @Then("^visualizo la leyenda (.*)$")
    public void visualizoLaLeyenda(String pLeyenda) {
        RegisterService.verificarLeyenda(pLeyenda);
    }

    @Then("visualizo la home page")
    public void visualizoLaHomePage() {
       RegisterService.visualizarHomePage();
    }


}
