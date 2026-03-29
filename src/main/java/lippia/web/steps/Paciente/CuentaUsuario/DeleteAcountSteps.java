package lippia.web.steps.Paciente.CuentaUsuario;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.CuentaUsuario.DeleteAcountService;
import lippia.web.services.Paciente.CuentaUsuario.LoginPacienteService;

public class DeleteAcountSteps extends PageSteps {
    @Then("visualizo la pagina de Perfil")
    public void visualizoLaPaginaDePerfil() {
       DeleteAcountService.visualizarPaginaPerfielUsuario();
    }

    @And("el usuario hace click en el boton Perfil")
    public void elUsuarioHaceClickEnElBotonPerfil() {
        DeleteAcountService.clickBotonPerfil();
    }

    @And("el usuario hace click en el boton eliminar mi cuenta")
    public void elUsuarioHaceClickEnElBotonEliminarMiCuenta() {
        DeleteAcountService.clickBotonBorrarCuenta();
    }

    @When("el usuario hace click en el boton cancelar")
    public void elUsuarioHaceClickEnElBotonCancelar() {
        DeleteAcountService.clickBotonCancelarElminacion();
    }

    @When("el usuario hace click en el boton Si, eliminar")
    public void elUsuarioHaceClickEnElBotonSiEliminar() {
        DeleteAcountService.clickBotonConfirmacionElminacion();
    }

    @Then("el usuario visualiza la pagina de Arche salud")
    public void elUsuarioVisualizaLaPaginaDeArcheSalud() {
        DeleteAcountService.visualizarPaginaPrincipalUsuario();
    }

    @Then("el usuario visualiza la pagina de Perfil")
    public void elUsuarioVisualizaLaPaginaDePerfil() {

    }

}
