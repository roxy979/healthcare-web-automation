package com.rosanacontreras.automation.services.medico;

import com.crowdar.core.actions.ActionManager;
import com.rosanacontreras.automation.constants.medico.ResumenConstants;
import org.testng.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.crowdar.driver.DriverManager;
import org.openqa.selenium.support.ui.Select;

public class ResumenService extends ActionManager {

    public static void pageExpedienteClinico(){
        waitPresence(ResumenConstants.TITLE_EXPEDIENTE_XPATH);
        Assert.assertTrue(getText(ResumenConstants.TITLE_EXPEDIENTE_XPATH).contains
                ("Expediente"),"No se encontro pagina");
    }
    public static void informacionPersonal(){
   waitPresence(ResumenConstants.TITLE_INF_PERSONAL_XPATH);
        Assert.assertTrue(getText(ResumenConstants.TITLE_INF_PERSONAL_XPATH).contains
               ("Información Personal"),"No se encontro pagina");
   }
    public static void clickConJS(String locator){
        WebDriver driver = DriverManager.getDriverInstance();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getElement(locator));
    }
    public static void clickBotonEditar(){
        waitPresence(ResumenConstants.EDIT_BUTTON_XPATH);
        clickConJS(ResumenConstants.EDIT_BUTTON_XPATH);
    }
    public static void seleccionargenero(String genero){
        waitPresence(ResumenConstants.SELECT_GENERO_XPATH);
        click(ResumenConstants.SELECT_GENERO_XPATH);
        String opcion = String.format(ResumenConstants.SELECT_GENERO_OPCION_XPATH, genero);
        click(opcion);
    }
    public static void seleccionarsexo(String sexo){
        sexo = sexo.trim();
        waitPresence(ResumenConstants.SELECT_SEX_XPATH);
        Select select = new Select(getElement(ResumenConstants.SELECT_SEX_XPATH));
        select.selectByVisibleText(sexo);
    }
    public static void seleccionarFactorRh(String factor){
        waitPresence(ResumenConstants.SELECT_FACTOR_XPATH);
        click(ResumenConstants.SELECT_FACTOR_XPATH);
        String opcion = String.format(ResumenConstants.SELECT_FACTOR_OPCION_XPATH,factor);
        click(opcion);
    }
   public static void ingresarDni(String numero){
        setInput(ResumenConstants.INPUT_DNI_XPATH,numero);
    }

    public static void ingresarFechaNac(String fecha){
        setInput(ResumenConstants.INPUT_FECHANAC_XPATH,fecha);
    }

    public static void seleccionarEstadoCivil(String estado){
        estado = estado.trim();
        waitPresence(ResumenConstants.SELECT_ESTCIVIL_XPATH);
        Select select = new Select(getElement(ResumenConstants.SELECT_ESTCIVIL_XPATH));
        select.selectByVisibleText(estado);
    }
    public static void seleccionarnacionalidad(String nacionalidad){
        nacionalidad = nacionalidad.trim();
        waitPresence(ResumenConstants.SELECT_NATIONALITY_XPATH);
        Select select = new Select(getElement(ResumenConstants.SELECT_NATIONALITY_XPATH));
        select.selectByVisibleText(nacionalidad);
    }
    public static void seleccionarprovincia(String provincia){
        provincia = provincia.trim();
        waitPresence(ResumenConstants.SELECT_STATE_XPATH);
        Select select = new Select(getElement(ResumenConstants.SELECT_STATE_XPATH));
        select.selectByVisibleText(provincia);
    }
    public static void ingresarCiudad(String ciudad){
        setInput(ResumenConstants.INPUT_CITY_XPATH,ciudad);
    }

    public static void ingresarDireccion(String direccion){
        setInput(ResumenConstants.INPUT_ADDRESS_XPATH,direccion);
    }

    public static void ingresarcp(String cp){
        setInput(ResumenConstants.INPUT_POSTAL_CODE_XPATH,cp);
    }

    public static void clickBotonEnviar(){
        click(ResumenConstants.BUTTON_INFOPERS_ENVIAR_XPATH);
    }

    public static void informacionPersonalRegistrada(){
        waitPresence(ResumenConstants.TOAST_SUCCESS_XPATH);
        String mensajeReal = getText(ResumenConstants.TOAST_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Resumen actualizado"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelar() {
        click(ResumenConstants.BUTTON_INFOPERS_CANCELAR_XPATH);
    }

    public static void DatosNoRegistrados() {
        Assert.assertFalse(isPresent(ResumenConstants.TOAST_SUCCESS_XPATH));
    }

    public static void seccionDatosAntropométricos(){
        waitPresence(ResumenConstants.TITLE_SECC_DATOS_XPATH);
        Assert.assertTrue(getText(ResumenConstants.TITLE_SECC_DATOS_XPATH).contains
                ("Datos Antropométricos"),"No se encontro pagina");
    }
    public static void clickBotonAgregar(){
        waitPresence(ResumenConstants.ADD_BUTTON_XPATH);
        clickConJS(ResumenConstants.ADD_BUTTON_XPATH);
        waitVisibility(ResumenConstants.MODAL_ANTROPOMETRICO_XPATH);
    }
    public static void ingresarPeso(String peso){
        setInput(ResumenConstants.INPUT_PESO_XPATH,peso);
    }

    public static void ingresarAltura(String ciudad){
        setInput(ResumenConstants.INPUT_ALTURA_XPATH,ciudad);
    }

    public static void clickBotonEnviarModal(){
        waitPresence(ResumenConstants.BUTTON_DATOS_SEND_XPATH);
        clickConJS(ResumenConstants.BUTTON_DATOS_SEND_XPATH);
    }
    public static void MensajeDeDatoAntropometrico(){
        waitPresence(ResumenConstants.TOAST_IA_SUCCESS_XPATH);
        String mensajeReal = getText(ResumenConstants.TOAST_IA_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Información antropométrica creada"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelarModal() {
        click(ResumenConstants.BUTTON_DATOS_CANCELAR_XPATH);
    }

    public static void DatosNoIngresados() {
        Assert.assertFalse(isPresent(ResumenConstants.TOAST_IA_SUCCESS_XPATH));
    }

    public static void clickPlanFarmacologico() {
        click(ResumenConstants.BUTTON_PLANFARMAC_XPATH);
    }

    public static void clickOrdenes() {
        click(ResumenConstants.BUTTON_ORDENES_XPATH);
    }
}

