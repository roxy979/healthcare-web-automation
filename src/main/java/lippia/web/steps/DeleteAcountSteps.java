package lippia.web.steps;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.DeleteAcountService;
import lippia.web.services.RegisterService;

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
}
