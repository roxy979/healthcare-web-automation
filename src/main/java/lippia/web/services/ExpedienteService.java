package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Expedienteconstants;
import org.testng.Assert;

public class ExpedienteService extends ActionManager {

    public static void pageExpedienteClinico(){
        waitPresence(Expedienteconstants.TITLE_EXPEDIENTE_XPATH);
        Assert.assertTrue(getText(Expedienteconstants.TITLE_EXPEDIENTE_XPATH).contains
                ("Expediente"),"No se encontro pagina");
    }
}

