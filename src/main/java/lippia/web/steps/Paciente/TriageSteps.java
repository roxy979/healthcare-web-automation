package lippia.web.steps.Paciente;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.CuentaUsuario.DeleteAcountService;
import lippia.web.services.Paciente.TriageService;

public class TriageSteps extends PageSteps {


    @And("hago click en el boton Triage")
    public void hagoClickEnElBotonTriage() {
        TriageService.clickBotonEmpezar();
    }



    @And("^seteo el campo altura con (.*)$")
    public void seteoElCampoAlturaConAltura(String altura) {
        TriageService.setCampoAltura(altura);
    }

    @And("^seteo el campo peso con (.*)$")
    public void seteoElCampoPesoConPeso(String peso) {
        TriageService.setCampoPeso(peso);
    }

    @And("hago click en el boton continuar")
    public void hagoClickEnElBotonContinuar() {
        TriageService.clickBotonContinuar();
    }

    @And("visualizo la pregunta {string}")
    public void visualizoLaPregunta(String arg0) {
        TriageService.visualizarPregunta();
    }

   /* @And("^selecciono la provincia (.*)$")
    public void seleccionoLaProvinciaProvincia() {
        TriageService.
    }

    @And("hago click en el boton siguiente")
    public void hagoClickEnElBotonSiguiente() {
        TriageService.clickBotonSiguiente();
    }

    @And("^selecciono el sexo (.*)$")
    public void seleccionoElSexoSexo() {
        TriageService.
    }

    @And("^selecciono la condicion (.*)$")
    public void seleccionoLaCondicionCondicion() {
        TriageService.
    }*/

    @And("visualizo el la leyenda {string}")
    public void visualizoElLaLeyenda(String pLeyenda) {
        TriageService.verifLeyendaExitosa(pLeyenda);
    }

    @When("hago click boton en ver proyeccion")
    public void hagoClickBotonEnVerProyeccion() {
        TriageService.clickBotonVerProyeccion();
    }

    @And("hago click en el boton Comenzar")
    public void hagoClickEnElBotonComenzar() {
        TriageService.clickBotonComenzar();
    }
}
