package lippia.web.services.Medico;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Medico.Homeconstants;
import org.testng.Assert;

public class HomeService extends ActionManager {
   public static void verificarHomePage(){
       waitPresence(Homeconstants.INICIO_PAGE_XPATH);
       String texto = getText(Homeconstants.INICIO_PAGE_XPATH);
       Assert.assertTrue(texto.contains("Inicio"), "No se encontro pagina Home");
}
    public static void clickCargarEstudiosMedicos() {
        click(Homeconstants.BUTTON_ESTMEDICO_XPATH);
    }
}
