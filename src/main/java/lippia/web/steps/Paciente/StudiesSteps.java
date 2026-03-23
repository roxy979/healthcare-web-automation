package lippia.web.steps.Paciente;

import cucumber.api.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.Paciente.StudiesService;

public class StudiesSteps {
    @When("realizo la carga de analisis de sangre")
    public void CargaDeAnalisisDeSangre() {
        StudiesService.clickCargarAnalisisSangre();
    }

    /* @And("presiono boton subir archivo")
     public void clickSubirArchivo(String archivo) {
        /* @And("El usuario importa el archivo {}")
         public void elUsuarioImportaElArchivoLoteCargaMasivaTxt(String archivo) {
             ExpedienteService.uploadFile(nombre archivo);
         }
         StudiesService.clickSubirArchivoSangre();
     }*/
    @And("El usuario importa el archivo {}")
    public void elUsuarioImportaElArchivo(String archivo) {
        StudiesService.uploadFileBlood(archivo);
    }

    @When("realizo la carga de analisis de orina")
    public void CargaDeAnalisisDeOrina() {
        StudiesService.clickCargarAnalisisOrina();
    }

    @Then("visualizo la proyeccion")
    public void visualizoLaProyeccion() {

    }
}
