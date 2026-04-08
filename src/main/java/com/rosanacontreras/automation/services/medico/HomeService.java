package com.rosanacontreras.automation.services.medico;

import com.crowdar.core.actions.ActionManager;
import com.rosanacontreras.automation.constants.medico.HomeConstants;
import org.testng.Assert;

public class HomeService extends ActionManager {
   public static void verificarHomePage(){
       waitPresence(HomeConstants.INICIO_PAGE_XPATH);
       String texto = getText(HomeConstants.INICIO_PAGE_XPATH);
       Assert.assertTrue(texto.contains("Inicio"), "No se encontro pagina Home");
}
    public static void clickCargarEstudiosMedicos() {
       click(HomeConstants.BUTTON_ESTMEDICO_XPATH);
    }
}
