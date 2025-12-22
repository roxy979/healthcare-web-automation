package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.CheckoutInformacionConstants;
import org.testng.Assert;

public class CheckoutInformacionService extends ActionManager {

    public static void completocamposobligatorios(String nombre, String apellido, String cp)
    {
        waitPresence(CheckoutInformacionConstants.PAGE_TITLE);
        Assert.assertTrue(getText(CheckoutInformacionConstants.PAGE_TITLE)
                .contains("Checkout: Your Information"), "No se encontro la pagina Checkout Information");
        setInput(CheckoutInformacionConstants.INPUT_FIRST_NAME, nombre);
        setInput(CheckoutInformacionConstants.INPUT_LAST_NAME, apellido);
        setInput(CheckoutInformacionConstants.INPUT_POSTAL_CODE, cp);
        click(CheckoutInformacionConstants.BUTTON_CONTINUE);
    }
}





