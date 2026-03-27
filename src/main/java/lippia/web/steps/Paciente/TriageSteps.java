package lippia.web.steps.Paciente;

import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.TriageService;

public class TriageSteps extends PageSteps {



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

    }

    @And("^selecciono la provincia (.*)$")
    public void seleccionoLaProvinciaProvincia(String provincia) {
        TriageService.seleccionarProvincia(provincia);
    }

    @And("hago click en el boton siguiente")
    public void hagoClickEnElBotonSiguiente() {
        TriageService.clickBotonSiguiente();
    }

    @And("^selecciono el sexo (.*)$")
    public void seleccionoElSexoSexo() {

    }

    @And("^selecciono la condicion (.*)$")
    public void seleccionoLaCondicionCondicion() {

    }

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

    @And("hago click en el boton continuarr")
    public void hagoClickEnElBotonContinuarr() {TriageService.clickBotonContinuarr();
    }
}
