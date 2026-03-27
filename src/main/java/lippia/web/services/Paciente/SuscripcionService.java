package lippia.web.services.Paciente;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.CuentaUsuario.RegisterConstants;
import lippia.web.constants.Paciente.SuscripcionConstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class SuscripcionService extends ActionManager {
    public static void visualizarPaginaAgendarCita() {
        WebElement element = waitPresence(SuscripcionConstants.TITULO_PAGINA_CITAS_XPATH);
        Assert.assertTrue(element.isDisplayed(),"El usuario no se encuentra en la pagina esperada");
    }


    public static void clickBotonPagar(){
        waitClickable(SuscripcionConstants.BOTON_PAGAR_MERCADO_PAGO_XPATH);
        click(SuscripcionConstants.BOTON_PAGAR_MERCADO_PAGO_XPATH);

    }
    public static void clickBotonHora(){
        waitClickable(SuscripcionConstants.BOTON_HORA_CITA_XPATH);
        click(SuscripcionConstants.BOTON_HORA_CITA_XPATH);

    }
    public static void clickBotonFecha(){
        waitClickable(SuscripcionConstants.BOTON_FECHA_CITA_XPATH);
        click(SuscripcionConstants.BOTON_FECHA_CITA_XPATH);

    }

    public static void clickBotonSiguiente(){
        waitClickable(SuscripcionConstants.BOTON_SIGUIENTE_XPATH);
        click(SuscripcionConstants.BOTON_SIGUIENTE_XPATH);

    }
}
