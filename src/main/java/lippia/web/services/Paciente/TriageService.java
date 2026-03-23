package lippia.web.services.Paciente;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.CuentaUsuario.RegisterConstants;
import lippia.web.constants.Paciente.TriageConstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class TriageService extends ActionManager {
    public static void clickBotonContinuar(){
        waitClickable(TriageConstants.BOTON_CONTINUAR_TRIAGE);
        click(TriageConstants.BOTON_CONTINUAR_TRIAGE);
    }
    public static void clickBotonSiguiente(){
        waitClickable(TriageConstants.BOTON_SIGUIENTE_TRIAGE);
        click(TriageConstants.BOTON_SIGUIENTE_TRIAGE);
    }
    public static void clickBotonComenzar(){
        waitClickable(TriageConstants.BOTON_COMENZAR_TRIAGE);
        click(TriageConstants.BOTON_COMENZAR_TRIAGE);
    }
    public static void clickBotonEmpezar(){
        waitClickable(TriageConstants.BOTON_EMPEZAR_TRIAGE);
        click(TriageConstants.BOTON_EMPEZAR_TRIAGE);
    }
    public static void clickBotonVerProyeccion(){
        waitClickable(TriageConstants.BOTON_VER_PROYECCION_TRIAGE);
        click(TriageConstants.BOTON_VER_PROYECCION_TRIAGE);
    }
    public static void setCampoAltura(String altura){
        waitPresence(TriageConstants.CAMPO_ALTURA_TRIAGE).isDisplayed();
        setInput(TriageConstants.CAMPO_ALTURA_TRIAGE, altura);
    }
    public static void setCampoPeso(String peso){
        waitPresence(TriageConstants.CAMPO_PESO_TRIAGE).isDisplayed();
        setInput(TriageConstants.CAMPO_PESO_TRIAGE, peso);
    }

    public static void verifLeyendaExitosa(String pLeyenda) {
        WebElement element = waitPresence(TriageConstants.TITULO_EXITOSO_TRIAGE);

        Assert.assertTrue(element.isDisplayed(), "El mensaje no está visible");

        Assert.assertEquals(
                element.getText().trim(),
                pLeyenda.trim(),
                "El mensaje no es el esperado"
        );
    }
    public static void visualizarPregunta(){

    }

}
