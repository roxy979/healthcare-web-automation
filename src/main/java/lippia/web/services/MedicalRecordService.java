package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.MedicalRecordconstants;
import org.testng.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.crowdar.driver.DriverManager;
import org.openqa.selenium.support.ui.Select;

public class MedicalRecordService extends ActionManager {

    public static void pageExpedienteClinico(){
        waitPresence(MedicalRecordconstants.TITLE_EXPEDIENTE_XPATH);
        Assert.assertTrue(getText(MedicalRecordconstants.TITLE_EXPEDIENTE_XPATH).contains
                ("Expediente"),"No se encontro pagina");
    }
    public static void informacionPersonal(){
   waitPresence(MedicalRecordconstants.TITLE_INF_PERSONAL_XPATH);
        Assert.assertTrue(getText(MedicalRecordconstants.TITLE_INF_PERSONAL_XPATH).contains
               ("Información Personal"),"No se encontro pagina");
   }
    public static void clickConJS(String locator){
        WebDriver driver = DriverManager.getDriverInstance();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getElement(locator));
    }
    public static void clickBotonEditar(){
        waitPresence(MedicalRecordconstants.EDIT_BUTTON_XPATH);
        clickConJS(MedicalRecordconstants.EDIT_BUTTON_XPATH);
    }
    public static void seleccionargenero(String genero){
        waitPresence(MedicalRecordconstants.SELECT_GENERO_XPATH);
        click(MedicalRecordconstants.SELECT_GENERO_XPATH);
        String opcion = String.format(MedicalRecordconstants.SELECT_GENERO_OPCION_XPATH, genero);
        click(opcion);
    }
    public static void seleccionarsexo(String sexo){
        sexo = sexo.trim();
        waitPresence(MedicalRecordconstants.SELECT_SEX_XPATH);
        Select select = new Select(getElement(MedicalRecordconstants.SELECT_SEX_XPATH));
        select.selectByVisibleText(sexo);
    }
    public static void seleccionarFactorRh(String factor){
        waitPresence(MedicalRecordconstants.SELECT_FACTOR_XPATH);
        click(MedicalRecordconstants.SELECT_FACTOR_XPATH);
        String opcion = String.format(MedicalRecordconstants.SELECT_FACTOR_OPCION_XPATH,factor);
        click(opcion);
    }
   public static void ingresarDni(String numero){
        setInput(MedicalRecordconstants.INPUT_DNI_XPATH,numero);
    }
    public static void ingresarFechaNac(String fecha){
        setInput(MedicalRecordconstants.INPUT_FECHANAC_XPATH,fecha);
    }
    public static void seleccionarEstadoCivil(String estado){
        estado = estado.trim();
        waitPresence(MedicalRecordconstants.SELECT_ESTCIVIL_XPATH);
        Select select = new Select(getElement(MedicalRecordconstants.SELECT_ESTCIVIL_XPATH));
        select.selectByVisibleText(estado);
    }
    public static void seleccionarnacionalidad(String nacionalidad){
        nacionalidad = nacionalidad.trim();
        waitPresence(MedicalRecordconstants.SELECT_NATIONALITY_XPATH);
        Select select = new Select(getElement(MedicalRecordconstants.SELECT_NATIONALITY_XPATH));
        select.selectByVisibleText(nacionalidad);
    }
    public static void seleccionarprovincia(String provincia){
        provincia = provincia.trim();
        waitPresence(MedicalRecordconstants.SELECT_STATE_XPATH);
        Select select = new Select(getElement(MedicalRecordconstants.SELECT_STATE_XPATH));
        select.selectByVisibleText(provincia);
    }
    public static void ingresarCiudad(String ciudad){
        setInput(MedicalRecordconstants.INPUT_CITY_XPATH,ciudad);
    }
    public static void ingresarDireccion(String direccion){
        setInput(MedicalRecordconstants.INPUT_ADDRESS_XPATH,direccion);
    }
    public static void ingresarcp(String cp){
        setInput(MedicalRecordconstants.INPUT_POSTAL_CODE_XPATH,cp);
    }
    public static void clickBotonEnviar(){
        click(MedicalRecordconstants.BUTTON_INFOPERS_ENVIAR_XPATH);
    }
    public static void informacionPersonalRegistrada(){
        waitPresence(MedicalRecordconstants.TOAST_SUCCESS_XPATH);
        String mensajeReal = getText(MedicalRecordconstants.TOAST_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Resumen actualizado"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelar() {
        click(MedicalRecordconstants.BUTTON_INFOPERS_CANCELAR_XPATH);
    }
    public static void DatosNoRegistrados() {
        Assert.assertFalse(isPresent(MedicalRecordconstants.TOAST_SUCCESS_XPATH));
    }
    public static void seccionDatosAntropométricos(){
        waitPresence(MedicalRecordconstants.TITLE_SECC_DATOS_XPATH);
        Assert.assertTrue(getText(MedicalRecordconstants.TITLE_SECC_DATOS_XPATH).contains
                ("Datos Antropométricos"),"No se encontro pagina");
    }
    public static void clickBotonAgregar(){
        waitPresence(MedicalRecordconstants.ADD_BUTTON_XPATH);
        clickConJS(MedicalRecordconstants.ADD_BUTTON_XPATH);
        waitVisibility(MedicalRecordconstants.MODAL_ANTROPOMETRICO_XPATH);
    }
    public static void ingresarPeso(String peso){
        setInput(MedicalRecordconstants.INPUT_PESO_XPATH,peso);
    }
    public static void ingresarAltura(String ciudad){
        setInput(MedicalRecordconstants.INPUT_ALTURA_XPATH,ciudad);
    }
    public static void clickBotonEnviarModal(){
        waitPresence(MedicalRecordconstants.BUTTON_DATOS_SEND_XPATH);
        clickConJS(MedicalRecordconstants.BUTTON_DATOS_SEND_XPATH);
    }
    public static void MensajeDeDatoAntropometrico(){
        waitPresence(MedicalRecordconstants.TOAST_IA_SUCCESS_XPATH);
        String mensajeReal = getText(MedicalRecordconstants.TOAST_IA_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Información antropométrica creada"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelarModal() {
        click(MedicalRecordconstants.BUTTON_DATOS_CANCELAR_XPATH);
    }
    public static void DatosNoIngresados() {
        Assert.assertFalse(isPresent(MedicalRecordconstants.TOAST_IA_SUCCESS_XPATH));
    }
    public static void clickPlanFarmacologico() {
        click(MedicalRecordconstants.BUTTON_PLANFARMAC_XPATH);
    }
    public static void revisarTriague(){
        waitPresence(MedicalRecordconstants.REVISAR_TRIAGUE_XPATH);
        String textReal = getText(MedicalRecordconstants.REVISAR_TRIAGUE_XPATH);
        Assert.assertTrue(textReal.contains("Primer paso - Revisar triage"),
                "Texto encontrado: " + textReal);
    }
    public static void clickOrdenes() {
        click(MedicalRecordconstants.BUTTON_PLANFARMAC_XPATH);
    }
}

