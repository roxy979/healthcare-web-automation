package lippia.web.services.Medico.MedicalRecord;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Medico.MedicalRecord.Resumenconstants;
import org.testng.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.crowdar.driver.DriverManager;
import org.openqa.selenium.support.ui.Select;

public class ResumenService extends ActionManager {

    public static void pageExpedienteClinico(){
        waitPresence(Resumenconstants.TITLE_EXPEDIENTE_XPATH);
        Assert.assertTrue(getText(Resumenconstants.TITLE_EXPEDIENTE_XPATH).contains
                ("Expediente"),"No se encontro pagina");
    }
    public static void informacionPersonal(){
   waitPresence(Resumenconstants.TITLE_INF_PERSONAL_XPATH);
        Assert.assertTrue(getText(Resumenconstants.TITLE_INF_PERSONAL_XPATH).contains
               ("Información Personal"),"No se encontro pagina");
   }
    public static void clickConJS(String locator){
        WebDriver driver = DriverManager.getDriverInstance();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", getElement(locator));
    }
    public static void clickBotonEditar(){
        waitPresence(Resumenconstants.EDIT_BUTTON_XPATH);
        clickConJS(Resumenconstants.EDIT_BUTTON_XPATH);
    }
    public static void seleccionargenero(String genero){
        waitPresence(Resumenconstants.SELECT_GENERO_XPATH);
        click(Resumenconstants.SELECT_GENERO_XPATH);
        String opcion = String.format(Resumenconstants.SELECT_GENERO_OPCION_XPATH, genero);
        click(opcion);
    }
    public static void seleccionarsexo(String sexo){
        sexo = sexo.trim();
        waitPresence(Resumenconstants.SELECT_SEX_XPATH);
        Select select = new Select(getElement(Resumenconstants.SELECT_SEX_XPATH));
        select.selectByVisibleText(sexo);
    }
    public static void seleccionarFactorRh(String factor){
        waitPresence(Resumenconstants.SELECT_FACTOR_XPATH);
        click(Resumenconstants.SELECT_FACTOR_XPATH);
        String opcion = String.format(Resumenconstants.SELECT_FACTOR_OPCION_XPATH,factor);
        click(opcion);
    }
   public static void ingresarDni(String numero){
        setInput(Resumenconstants.INPUT_DNI_XPATH,numero);
    }

    public static void ingresarFechaNac(String fecha){
        setInput(Resumenconstants.INPUT_FECHANAC_XPATH,fecha);
    }

    public static void seleccionarEstadoCivil(String estado){
        estado = estado.trim();
        waitPresence(Resumenconstants.SELECT_ESTCIVIL_XPATH);
        Select select = new Select(getElement(Resumenconstants.SELECT_ESTCIVIL_XPATH));
        select.selectByVisibleText(estado);
    }
    public static void seleccionarnacionalidad(String nacionalidad){
        nacionalidad = nacionalidad.trim();
        waitPresence(Resumenconstants.SELECT_NATIONALITY_XPATH);
        Select select = new Select(getElement(Resumenconstants.SELECT_NATIONALITY_XPATH));
        select.selectByVisibleText(nacionalidad);
    }
    public static void seleccionarprovincia(String provincia){
        provincia = provincia.trim();
        waitPresence(Resumenconstants.SELECT_STATE_XPATH);
        Select select = new Select(getElement(Resumenconstants.SELECT_STATE_XPATH));
        select.selectByVisibleText(provincia);
    }
    public static void ingresarCiudad(String ciudad){
        setInput(Resumenconstants.INPUT_CITY_XPATH,ciudad);
    }

    public static void ingresarDireccion(String direccion){
        setInput(Resumenconstants.INPUT_ADDRESS_XPATH,direccion);
    }

    public static void ingresarcp(String cp){
        setInput(Resumenconstants.INPUT_POSTAL_CODE_XPATH,cp);
    }

    public static void clickBotonEnviar(){
        click(Resumenconstants.BUTTON_INFOPERS_ENVIAR_XPATH);
    }

    public static void informacionPersonalRegistrada(){
        waitPresence(Resumenconstants.TOAST_SUCCESS_XPATH);
        String mensajeReal = getText(Resumenconstants.TOAST_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Resumen actualizado"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelar() {
        click(Resumenconstants.BUTTON_INFOPERS_CANCELAR_XPATH);
    }

    public static void DatosNoRegistrados() {
        Assert.assertFalse(isPresent(Resumenconstants.TOAST_SUCCESS_XPATH));
    }

    public static void seccionDatosAntropométricos(){
        waitPresence(Resumenconstants.TITLE_SECC_DATOS_XPATH);
        Assert.assertTrue(getText(Resumenconstants.TITLE_SECC_DATOS_XPATH).contains
                ("Datos Antropométricos"),"No se encontro pagina");
    }
    public static void clickBotonAgregar(){
        waitPresence(Resumenconstants.ADD_BUTTON_XPATH);
        clickConJS(Resumenconstants.ADD_BUTTON_XPATH);
        waitVisibility(Resumenconstants.MODAL_ANTROPOMETRICO_XPATH);
    }
    public static void ingresarPeso(String peso){
        setInput(Resumenconstants.INPUT_PESO_XPATH,peso);
    }

    public static void ingresarAltura(String ciudad){
        setInput(Resumenconstants.INPUT_ALTURA_XPATH,ciudad);
    }

    public static void clickBotonEnviarModal(){
        waitPresence(Resumenconstants.BUTTON_DATOS_SEND_XPATH);
        clickConJS(Resumenconstants.BUTTON_DATOS_SEND_XPATH);
    }
    public static void MensajeDeDatoAntropometrico(){
        waitPresence(Resumenconstants.TOAST_IA_SUCCESS_XPATH);
        String mensajeReal = getText(Resumenconstants.TOAST_IA_SUCCESS_XPATH);
        Assert.assertTrue(mensajeReal.contains("Información antropométrica creada"),
                "No se mostró el mensaje de confirmación. Texto encontrado: " + mensajeReal);
    }
    public static void clickBotonCancelarModal() {
        click(Resumenconstants.BUTTON_DATOS_CANCELAR_XPATH);
    }

    public static void DatosNoIngresados() {
        Assert.assertFalse(isPresent(Resumenconstants.TOAST_IA_SUCCESS_XPATH));
    }

    public static void clickPlanFarmacologico() {
        click(Resumenconstants.BUTTON_PLANFARMAC_XPATH);
    }

    public static void clickOrdenes() {
        click(Resumenconstants.BUTTON_ORDENES_XPATH);
    }
}

