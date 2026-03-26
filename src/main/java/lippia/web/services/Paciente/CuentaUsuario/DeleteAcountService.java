package lippia.web.services.Paciente.CuentaUsuario;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.CuentaUsuario.DeleteAcountConstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class DeleteAcountService extends ActionManager {
    public static void clickBotonPerfil() {
        waitPresence(DeleteAcountConstants.BUTTON_PROFILE_XPATH);
        click(DeleteAcountConstants.BUTTON_PROFILE_XPATH);
    }
    public static void clickBotonBorrarCuenta() {
        waitPresence(DeleteAcountConstants.BUTTON_DELETE_ACCOUNT_XPATH);
        click(DeleteAcountConstants.BUTTON_DELETE_ACCOUNT_XPATH);
    }
    public static void clickBotonConfirmacionElminacion() {
        waitPresence(DeleteAcountConstants.BUTTON_CONFIRM_DELETE_ACCOUNT_XPATH);
        click(DeleteAcountConstants.BUTTON_CONFIRM_DELETE_ACCOUNT_XPATH);
    }
    public static void clickBotonCancelarElminacion() {
        waitPresence(DeleteAcountConstants.BUTTON_CANCEL_DELETE_ACCOUNT_XPATH);
        click(DeleteAcountConstants.BUTTON_CANCEL_DELETE_ACCOUNT_XPATH);
    }
    public static void visualizarPaginaPrincipalUsuario() {
        WebElement element = waitPresence(DeleteAcountConstants.TITLE_PRINCIPAL_PAGE_USER_XPATH);
        Assert.assertTrue(element.isDisplayed(),"El usuario no se encuentra en la pagina principal");
    }
    public static void visualizarPaginaPerfielUsuario() {
        WebElement element = waitPresence(DeleteAcountConstants.BUTTON_PROFILE_XPATH);
        Assert.assertTrue(element.isDisplayed(),"El usuario no se encuentra en la pagina principal");
    }
}
