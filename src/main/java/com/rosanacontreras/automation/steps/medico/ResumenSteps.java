package com.rosanacontreras.automation.steps.medico;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.rosanacontreras.automation.services.medico.ResumenService;

public class ResumenSteps extends PageSteps {

    @Then("el usuario visualiza pagina de Expediente del paciente")
    public void pageExpedienteClinico() {
        ResumenService.pageExpedienteClinico();
    }
    @When("el usuario se encuentra en la seccion Informacion personal")
    public void SeccionInformacionPersonal() {
        ResumenService.informacionPersonal();
    }
    @And("el usuario presiona boton Editar")
    public void presionoBotonEditar() {
        ResumenService.clickBotonEditar();
    }
    @And("^el usuario selecciona opcion (.*) en campo genero$")
    public void seleccionoOpcionEnCampoGenero(String genero) {
        ResumenService.seleccionargenero(genero);
    }
    @And("^el usuario selecciona opcion (.*) en campo sexo$")
    public void seleccionoOpcionEnCampoSexo(String sexo) {
        ResumenService.seleccionarsexo(sexo);
    }
    @And("^el usuario selecciona opcion (.*) del factor Rh$")
    public void seleccionoOpcionDelFactorRh(String factor) {
        ResumenService.seleccionarFactorRh(factor);
    }
    @And("^el usuario ingresa documento (.*)$")
    public void ingresoDocumento(String numero) {
        ResumenService.ingresarDni(numero);
    }
    @And("^el usuario ingresa (.*) en campo Fecha de nacimiento$")
    public void ingresoEnCampoFechaDeNacimiento(String fecha) {
        ResumenService.ingresarFechaNac(fecha);
    }
    @And("^el usuario selecciona opcion (.*) en campo Estado civil$")
    public void seleccionoOpcionEnCampoEstadoCivil(String estado) {
        ResumenService.seleccionarEstadoCivil(estado);
    }
    @And("^el usuario selecciona opcion (.*) en campo Nacionalidad$")
    public void seleccionoOpcionEnCampoNacionalidad(String nacionalidad) {
        ResumenService.seleccionarnacionalidad(nacionalidad);
    }
    @And("^el usuario selecciona opcion (.*) en campo Provincia$")
    public void seleccionoOpcionEnCampoProvincia(String provincia) {
        ResumenService.seleccionarprovincia(provincia);
    }
    @And("^el usuario ingresa ciudad (.*) en campo Ciudad$")
    public void ingresoCiudadEnCampoCiudad(String ciudad){
        ResumenService.ingresarCiudad(ciudad);
    }
    @And("^el usuario ingresa direccion (.*) en campo Direccion$")
    public void ingresoDireccionEnCampoDireccion(String direccion) {
        ResumenService.ingresarDireccion(direccion);
    }
    @And("^el usuario ingresa CP (.*) en campo Codigo Postal$")
    public void ingresoCPEnCampoCodigoPostal(String cp) {
        ResumenService.ingresarcp(cp);
    }
    @And("el usuario presiona boton Enviar")
    public void clickBotonEnviar() {
        ResumenService.clickBotonEnviar();
    }
    @Then("el usuario visualiza informacion registrada")
    public void informacionPersonalRegistrada() {
        ResumenService.informacionPersonalRegistrada();
    }
    @And("el usuario presiona boton Cancelar")
    public void presionoBotonCancelar() {
        ResumenService.clickBotonCancelar();
    }
    @Then("el usuario visualiza el formulario sin cambios")
    public void visualizoElFormularioSinCambios() {
        ResumenService.DatosNoRegistrados();
    }
    @When("el usuario se encuentra en la seccion Datos Antropométricos")
    public void SeccionDatosAntropométricos() {
        ResumenService.seccionDatosAntropométricos();
    }
    @And("el usuario presiona boton agregar")
    public void presionoBotonAgregar() {
        ResumenService.clickBotonAgregar();
    }
    @And("^el usuario ingresa el valor (.*) en campo Peso$")
    public void ingresoElValorEnCampoPeso(String peso) {
        ResumenService.ingresarPeso(peso);
    }
    @And("^el usuario ingresa el valor (.*) en campo Altura$")
    public void ingresoElValorEnCampoAltura(String altura) {
        ResumenService.ingresarAltura(altura);
    }
    @And("el usuario presiona boton Enviar del modal")
    public void clickBotonEnviarModal() {
        ResumenService.clickBotonEnviarModal();
    }
    @Then("el usuario visualiza mensaje de datos registrados")
    public void MensajeDeDatoAntropometrico() {
        ResumenService.MensajeDeDatoAntropometrico();
    }
    @And("el usuario presiona boton Cancelar del modal")
    public void BotonCancelarDelModal() {
        ResumenService.clickBotonCancelarModal();
    }
    @Then("el usuario visualiza que no registraron datos")
    public void visualizoQueNoRegistraronDatos() {
        ResumenService.DatosNoIngresados();
    }
    @When("el usuario presiona la solapa Plan Farmacologico")
    public void cuandoPresionoLaSolapaPlanFarmacologico() {
        ResumenService.clickPlanFarmacologico();
    }
    @When("el usuario presiona la solapa Ordenes")
    public void cuandoPresionoLaSolapaOrdenes() {
        ResumenService.clickOrdenes();
    }
}
