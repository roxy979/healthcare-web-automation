package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.ExpedienteService;

public class ExpedienteSteps extends PageSteps {

    @Then("visualizo pagina de Expediente del paciente")
    public void pageExpedienteClinico() {
        ExpedienteService.pageExpedienteClinico();
    }
    @When("me encuentro en la seccion Informacion personal")
    public void SeccionInformacionPersonal() {
        ExpedienteService.informacionPersonal();
    }
    @And("presiono boton Editar")
    public void presionoBotonEditar() {
        ExpedienteService.clickBotonEditar();
    }
    @And("^selecciono opcion (.*) en campo genero$")
    public void seleccionoOpcionEnCampoGenero(String genero) {
        ExpedienteService.seleccionargenero(genero);
    }
    @And("^selecciono opcion (.*) en campo sexo$")
    public void seleccionoOpcionEnCampoSexo(String sexo) {
        ExpedienteService.seleccionarsexo(sexo);
    }
    @And("^selecciono opcion (.*) del factor Rh$")
    public void seleccionoOpcionDelFactorRh(String factor) {
        ExpedienteService.seleccionarFactorRh(factor);
    }
    @And("^ingreso documento (.*)$")
    public void ingresoDocumento(String numero) {
        ExpedienteService.ingresarDni(numero);
    }
    @And("^ingreso (.*) en campo Fecha de nacimiento$")
    public void ingresoEnCampoFechaDeNacimiento(String fecha) {
        ExpedienteService.ingresarFechaNac(fecha);
    }
    @And("^selecciono opcion (.*) en campo Estado civil$")
    public void seleccionoOpcionEnCampoEstadoCivil(String estado) {
        ExpedienteService.seleccionarEstadoCivil(estado);
    }
    @And("^selecciono opcion (.*) en campo Nacionalidad$")
    public void seleccionoOpcionEnCampoNacionalidad(String nacionalidad) {
        ExpedienteService.seleccionarnacionalidad(nacionalidad);
    }
    @And("^selecciono opcion (.*) en campo Provincia$")
    public void seleccionoOpcionEnCampoProvincia(String provincia) {
        ExpedienteService.seleccionarprovincia(provincia);
    }
    @And("^ingreso ciudad (.*) en campo Ciudad$")
    public void ingresoCiudadEnCampoCiudad(String ciudad){
        ExpedienteService.ingresarCiudad(ciudad);
    }
    @And("^ingreso direccion (.*) en campo Direccion$")
    public void ingresoDireccionEnCampoDireccion(String direccion) {
        ExpedienteService.ingresarDireccion(direccion);
    }
    @And("^ingreso CP (.*) en campo Codigo Postal$")
    public void ingresoCPEnCampoCodigoPostal(String cp) {
        ExpedienteService.ingresarcp(cp);
    }
    @And("presiono boton Enviar")
    public void clickBotonEnviar() {
     ExpedienteService.clickBotonEnviar();
    }
    @Then("visualizo informacion registrada")
    public void informacionPersonalRegistrada() {
        ExpedienteService.informacionPersonalRegistrada();
    }
    @And("presiono boton Cancelar")
    public void presionoBotonCancelar() {
        ExpedienteService.clickBotonCancelar();
    }
    @Then("visualizo el formulario sin cambios")
    public void visualizoElFormularioSinCambios() {
        ExpedienteService.DatosNoRegistrados();
    }
    @When("me encuentro en la seccion Datos Antropométricos")
    public void SeccionDatosAntropométricos() {
        ExpedienteService.seccionDatosAntropométricos();
    }
    @And("presiono boton agregar")
    public void presionoBotonAgregar() {
        ExpedienteService.clickBotonAgregar();
    }
    @And("^ingreso el valor (.*) en campo Peso$")
    public void ingresoElValorEnCampoPeso(String peso) {
        ExpedienteService.ingresarPeso(peso);
    }
    @And("^ingreso el valor (.*) en campo Altura$")
    public void ingresoElValorEnCampoAltura(String altura) {
        ExpedienteService.ingresarAltura(altura);
    }
    @And("presiono boton Enviar del modal")
    public void clickBotonEnviarModal() {
        ExpedienteService.clickBotonEnviarModal();
    }
    @Then("visualizo mensaje de datos registrados")
    public void MensajeDeDatoAntropometrico() {
        ExpedienteService.MensajeDeDatoAntropometrico();
    }
    @And("presiono boton Cancelar del modal")
    public void BotonCancelarDelModal() {
        ExpedienteService.clickBotonCancelarModal();
    }
    @Then("visualizo que no registraron datos")
    public void visualizoQueNoRegistraronDatos() {
        ExpedienteService.DatosNoIngresados();
    }
}
