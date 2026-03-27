package lippia.web.steps.Paciente;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.StudiesService;

public class StudiesSteps {
    @When("el usuario realiza la carga de analisis de sangre")
    public void CargaDeAnalisisDeSangre() {
        StudiesService.clickCargarAnalisisSangre();
    }

    @And("El usuario importa el archivo {}")
    public void elUsuarioImportaElArchivo(String archivo) {
        StudiesService.uploadFileBlood(archivo);
    }
    @And("^el usuario selecciona la fecha (.*) (.*) (.*)$")
    public void seleccionoLaFecha(String dia ,String mes,String anio){
        StudiesService.SeleccionFechaAnalisis(dia,mes,anio);
    }
    @And("el usuario acepta la fecha seleccionada")
    public void aceptoLaFechaSeleccionada() {
        StudiesService.aceptoFechaSeleccionada();
    }



    @Then("visualizo la proyeccion")
    public void visualizoLaProyeccion() {

    }

}
