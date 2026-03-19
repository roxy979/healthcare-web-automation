package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.MedicalRecordService;

public class MedicalRecordSteps extends PageSteps {

    @Then("visualizo pagina de Expediente del paciente")
    public void pageExpedienteClinico() {
        MedicalRecordService.pageExpedienteClinico();
    }
    @When("me encuentro en la seccion Informacion personal")
    public void SeccionInformacionPersonal() {
        MedicalRecordService.informacionPersonal();
    }
    @And("presiono boton Editar")
    public void presionoBotonEditar() {
        MedicalRecordService.clickBotonEditar();
    }
    @And("^selecciono opcion (.*) en campo genero$")
    public void seleccionoOpcionEnCampoGenero(String genero) {
        MedicalRecordService.seleccionargenero(genero);
    }
    @And("^selecciono opcion (.*) en campo sexo$")
    public void seleccionoOpcionEnCampoSexo(String sexo) {
        MedicalRecordService.seleccionarsexo(sexo);
    }
    @And("^selecciono opcion (.*) del factor Rh$")
    public void seleccionoOpcionDelFactorRh(String factor) {
        MedicalRecordService.seleccionarFactorRh(factor);
    }
    @And("^ingreso documento (.*)$")
    public void ingresoDocumento(String numero) {
        MedicalRecordService.ingresarDni(numero);
    }
    @And("^ingreso (.*) en campo Fecha de nacimiento$")
    public void ingresoEnCampoFechaDeNacimiento(String fecha) {
        MedicalRecordService.ingresarFechaNac(fecha);
    }
    @And("^selecciono opcion (.*) en campo Estado civil$")
    public void seleccionoOpcionEnCampoEstadoCivil(String estado) {
        MedicalRecordService.seleccionarEstadoCivil(estado);
    }
    @And("^selecciono opcion (.*) en campo Nacionalidad$")
    public void seleccionoOpcionEnCampoNacionalidad(String nacionalidad) {
        MedicalRecordService.seleccionarnacionalidad(nacionalidad);
    }
    @And("^selecciono opcion (.*) en campo Provincia$")
    public void seleccionoOpcionEnCampoProvincia(String provincia) {
        MedicalRecordService.seleccionarprovincia(provincia);
    }
    @And("^ingreso ciudad (.*) en campo Ciudad$")
    public void ingresoCiudadEnCampoCiudad(String ciudad){
        MedicalRecordService.ingresarCiudad(ciudad);
    }
    @And("^ingreso direccion (.*) en campo Direccion$")
    public void ingresoDireccionEnCampoDireccion(String direccion) {
        MedicalRecordService.ingresarDireccion(direccion);
    }
    @And("^ingreso CP (.*) en campo Codigo Postal$")
    public void ingresoCPEnCampoCodigoPostal(String cp) {
        MedicalRecordService.ingresarcp(cp);
    }
    @And("presiono boton Enviar")
    public void clickBotonEnviar() {
     MedicalRecordService.clickBotonEnviar();
    }
    @Then("visualizo informacion registrada")
    public void informacionPersonalRegistrada() {
        MedicalRecordService.informacionPersonalRegistrada();
    }
    @And("presiono boton Cancelar")
    public void presionoBotonCancelar() {
        MedicalRecordService.clickBotonCancelar();
    }
    @Then("visualizo el formulario sin cambios")
    public void visualizoElFormularioSinCambios() {
        MedicalRecordService.DatosNoRegistrados();
    }
    @When("me encuentro en la seccion Datos Antropométricos")
    public void SeccionDatosAntropométricos() {
        MedicalRecordService.seccionDatosAntropométricos();
    }
    @And("presiono boton agregar")
    public void presionoBotonAgregar() {
        MedicalRecordService.clickBotonAgregar();
    }
    @And("^ingreso el valor (.*) en campo Peso$")
    public void ingresoElValorEnCampoPeso(String peso) {
        MedicalRecordService.ingresarPeso(peso);
    }
    @And("^ingreso el valor (.*) en campo Altura$")
    public void ingresoElValorEnCampoAltura(String altura) {
        MedicalRecordService.ingresarAltura(altura);
    }
    @And("presiono boton Enviar del modal")
    public void clickBotonEnviarModal() {
        MedicalRecordService.clickBotonEnviarModal();
    }
    @Then("visualizo mensaje de datos registrados")
    public void MensajeDeDatoAntropometrico() {
        MedicalRecordService.MensajeDeDatoAntropometrico();
    }
    @And("presiono boton Cancelar del modal")
    public void BotonCancelarDelModal() {
        MedicalRecordService.clickBotonCancelarModal();
    }
    @Then("visualizo que no registraron datos")
    public void visualizoQueNoRegistraronDatos() {
        MedicalRecordService.DatosNoIngresados();
    }

    @When("cuando presiono la solapa Plan Farmacologico")
    public void cuandoPresionoLaSolapaPlanFarmacologico() {
        MedicalRecordService.clickPlanFarmacologico();
    }
    @And("presiono boton para revisar triague")
    public void presionoBotonParaRevisarTriague() {
        MedicalRecordService.revisarTriague();
    }

    @When("cuando presiono la solapa Ordenes")
    public void cuandoPresionoLaSolapaOrdenes() {
        MedicalRecordService.clickOrdenes();
    }
}
