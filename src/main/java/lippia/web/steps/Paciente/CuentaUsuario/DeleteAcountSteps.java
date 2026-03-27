package lippia.web.steps.Paciente.CuentaUsuario;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.CuentaUsuario.DeleteAcountService;

public class DeleteAcountSteps extends PageSteps {


    @And("hago click en el boton Perfil")
    public void hagoClickEnElBotonPerfil() {
        DeleteAcountService.clickBotonPerfil();
    }

    @And("hago click en el boton eliminar mi cuenta")
    public void hagoClickEnElBotonEliminarMiCuenta() {
        DeleteAcountService.clickBotonBorrarCuenta();
    }

    @When("hago click en el boton Si, eliminar")
    public void hagoClickEnElBotonSiEliminar() {
      DeleteAcountService.clickBotonConfirmacionElminacion();
    }

    @Then("visualizo la pagina de Arche salud")
    public void visualizoLaPaginaDeArcheSalud() {
        DeleteAcountService.visualizarPaginaPrincipalUsuario();
    }

    @When("hago click en el boton cancelar")
    public void hagoClickEnElBotonCancelar() {
        DeleteAcountService.clickBotonCancelarElminacion();
    }

    @Then("visualizo la pagina de Perfil")
    public void visualizoLaPaginaDePerfil() {
       DeleteAcountService.visualizarPaginaPerfielUsuario();
    }
}
