package com.rosanacontreras.automation.services.medico;

import com.crowdar.core.actions.ActionManager;
import com.rosanacontreras.automation.constants.medico.OrdenesConstants;
import org.testng.Assert;

public class OrdenesService extends ActionManager {
   public static void pageOrdenes(){
       waitPresence(OrdenesConstants.TEXT_ORDEN_VACIA_XPATH);
       String texto = getText(OrdenesConstants.TEXT_ORDEN_VACIA_XPATH);
       Assert.assertTrue(texto.contains("No se han registrado recetas"), "No existe este texto");
}
    public static void OrdenesRegistradas(){
        waitPresence(OrdenesConstants.CARD_ORDEN_XPATH);
        String texto = getText(OrdenesConstants.CARD_ORDEN_XPATH);
        Assert.assertTrue(texto.contains("Diagnóstico"), "No existe este texto");
}
    }
