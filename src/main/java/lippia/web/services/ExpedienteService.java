package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Expedienteconstants;
import org.testng.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.crowdar.driver.DriverManager;
import org.openqa.selenium.support.ui.Select;

public class ExpedienteService extends ActionManager {

    public static void pageExpedienteClinico(){
        waitPresence(Expedienteconstants.TITLE_EXPEDIENTE_XPATH);
        Assert.assertTrue(getText(Expedienteconstants.TITLE_EXPEDIENTE_XPATH).contains
                ("Expediente"),"No se encontro pagina");
    }
    public static void informacionPersonal(){
   waitPresence(Expedienteconstants.TITLE_INF_PERSONAL_XPATH);
        Assert.assertTrue(getText(Expedienteconstants.TITLE_INF_PERSONAL_XPATH).contains
               ("Información Personal"),"No se encontro pagina");
   }
    public static void clickConJS(String locator){
        WebDriver driver = DriverManager.getDriverInstance();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getElement(locator));
    }
    public static void clickBotonEditar(){
        waitPresence(Expedienteconstants.EDIT_BUTTON_XPATH);
        clickConJS(Expedienteconstants.EDIT_BUTTON_XPATH);
    }
    public static void seleccionargenero(String genero){
        waitPresence(Expedienteconstants.SELECT_GENERO_XPATH);
        click(Expedienteconstants.SELECT_GENERO_XPATH);
        String opcion1 = String.format(Expedienteconstants.SELECT_GENERO_OPCION_XPATH, genero);
        click(opcion1);
    }
    public static void seleccionarsexo(String sexo){
        sexo = sexo.trim();
        waitPresence(Expedienteconstants.SELECT_SEX_XPATH);
        Select select = new Select(getElement(Expedienteconstants.SELECT_SEX_XPATH));
        select.selectByVisibleText(sexo);
    }
    public static void seleccionarFactorRh(String factor){
        waitPresence(Expedienteconstants.SELECT_FACTOR_XPATH);
        click(Expedienteconstants.SELECT_FACTOR_XPATH);
        String opcion = String.format(Expedienteconstants.SELECT_FACTOR_OPCION_XPATH,factor);
        click(opcion);
    }
   public static void ingresarDni(String numero){
        setInput(Expedienteconstants.INPUT_DNI_XPATH,numero);
    }
    public static void ingresarFechaNac(String fecha){
        setInput(Expedienteconstants.INPUT_FECHANAC_XPATH,fecha);
    }
    public static void seleccionarEstadoCivil(String estado){
        estado = estado.trim();
        waitPresence(Expedienteconstants.SELECT_ESTCIVIL_XPATH);
        Select select = new Select(getElement(Expedienteconstants.SELECT_ESTCIVIL_XPATH));
        select.selectByVisibleText(estado);
    }
    public static void seleccionarnacionalidad(String nacionalidad){
        nacionalidad = nacionalidad.trim();
        waitPresence(Expedienteconstants.SELECT_NATIONALITY_XPATH);
        Select select = new Select(getElement(Expedienteconstants.SELECT_NATIONALITY_XPATH));
        select.selectByVisibleText(nacionalidad);
    }
    public static void seleccionarprovincia(String provincia){
        provincia = provincia.trim();
        waitPresence(Expedienteconstants.SELECT_STATE_XPATH);
        Select select = new Select(getElement(Expedienteconstants.SELECT_STATE_XPATH));
        select.selectByVisibleText(provincia);
    }
    public static void ingresarCiudad(String ciudad){
        setInput(Expedienteconstants.INPUT_CITY_XPATH,ciudad);
    }
    public static void ingresarDireccion(String direccion){
        setInput(Expedienteconstants.INPUT_ADDRESS_XPATH,direccion);
    }
    public static void ingresarcp(String cp){
        setInput(Expedienteconstants.INPUT_POSTAL_CODE_XPATH,cp);
    }
    public static void clickBotonEnviar(){
        click(Expedienteconstants.BUTTON_INFOPERS_ENVIAR_XPATH);
    }
    public static void informacionPersonalRegistrada(){
        waitPresence(Expedienteconstants.TOAST_SUCCESS_XPATH);
        String mensajeReal = getText(Expedienteconstants.TOAST_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Resumen actualizado"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelar() {
        click(Expedienteconstants.BUTTON_INFOPERS_CANCELAR_XPATH);
    }
    public static void DatosNoRegistrados() {
        Assert.assertFalse(isPresent(Expedienteconstants.TOAST_SUCCESS_XPATH));
    }
    public static void seccionDatosAntropométricos(){
        waitPresence(Expedienteconstants.TITLE_SECC_DATOS_XPATH);
        Assert.assertTrue(getText(Expedienteconstants.TITLE_SECC_DATOS_XPATH).contains
                ("Datos Antropométricos"),"No se encontro pagina");
    }
    public static void clickBotonAgregar(){
        waitPresence(Expedienteconstants.ADD_BUTTON_XPATH);
        clickConJS(Expedienteconstants.ADD_BUTTON_XPATH);
        waitVisibility(Expedienteconstants.MODAL_ANTROPOMETRICO_XPATH);
    }
    public static void ingresarPeso(String peso){
        setInput(Expedienteconstants.INPUT_PESO_XPATH,peso);
    }
    public static void ingresarAltura(String ciudad){
        setInput(Expedienteconstants.INPUT_ALTURA_XPATH,ciudad);
    }
    public static void clickBotonEnviarModal(){
        waitPresence(Expedienteconstants.BUTTON_DATOS_SEND_XPATH);
        clickConJS(Expedienteconstants.BUTTON_DATOS_SEND_XPATH);
    }
    public static void MensajeDeDatoAntropometrico(){
        waitPresence(Expedienteconstants.TOAST_IA_SUCCESS_XPATH);
        String mensajeReal = getText(Expedienteconstants.TOAST_IA_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Información antropométrica creada"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelarModal() {
        click(Expedienteconstants.BUTTON_DATOS_CANCELAR_XPATH);
    }
    public static void DatosNoIngresados() {
        Assert.assertFalse(isPresent(Expedienteconstants.TOAST_IA_SUCCESS_XPATH));
    }
}

