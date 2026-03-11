package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Homeconstants;
import org.testng.Assert;

public class HomeService extends ActionManager {
    public static void verificarHomePage(){
        waitPresence(Homeconstants.TITLE_PAGE_XPATH);
        Assert.assertTrue(getText(Homeconstants.TITLE_PAGE_XPATH).contains
                ("Balance"),"No se encontro pagina");
    }
}
