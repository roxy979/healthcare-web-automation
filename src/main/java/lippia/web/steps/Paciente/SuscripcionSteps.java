package lippia.web.steps.Paciente;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.SuscripcionService;
import lippia.web.services.Paciente.TriageService;

public class SuscripcionSteps extends PageSteps {
    @And("hago click en el boton Triage")
    public void hagoClickEnElBotonTriage() {
        TriageService.clickBotonEmpezar();
    }

    @When("el usuario visualiza la pagina de primera consulta")
    public void elUsuarioVisualizaLaPaginaDePrimeraConsulta() {
        SuscripcionService.visualizarPaginaAgendarCita();
    }

    @And("el usuario hace click en el boton Paga con mercado pago")
    public void elUsuarioHaceClickEnElBotonPagaConMercadoPago() {
        SuscripcionService.clickBotonPagar();
    }

    @And("el usuario hace click en el boton siguiente")
    public void elUsuarioHaceClickEnElBotonSiguiente() {
        SuscripcionService.clickBotonSiguiente();
    }

    @And("el usuario selecciona una fecha para la cita")
    public void elUsuarioSeleccionaUnaFechaParaLaCita() {
        SuscripcionService.clickBotonFecha();
    }

    @And("el usuario selecciona un horario")
    public void elUsuarioSeleccionaUnHorario() {
        SuscripcionService.clickBotonHora();
    }
}
