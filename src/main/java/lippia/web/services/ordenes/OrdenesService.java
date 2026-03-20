package lippia.web.services.ordenes;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Homeconstants;
import lippia.web.constants.ordenes.Ordenesconstants;
import org.testng.Assert;

public class OrdenesService extends ActionManager {
   public static void pageOrdenes(){
       waitPresence(Ordenesconstants.TEXT_ORDEN_VACIA_XPATH);
       String texto = getText(Ordenesconstants.TEXT_ORDEN_VACIA_XPATH);
       Assert.assertTrue(texto.contains("No se han registrado recetas"), "No existe este texto");
}
    public static void OrdenesRegistradas(){
        waitPresence(Ordenesconstants.CARD_ORDEN_XPATH);
        String texto = getText(Ordenesconstants.CARD_ORDEN_XPATH);
        Assert.assertTrue(texto.contains("Diagnóstico"), "No existe este texto");

}
    }
