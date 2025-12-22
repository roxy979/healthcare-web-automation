package lippia.web.services;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Loginconstants;
import org.testng.Assert;
import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginService extends ActionManager {
    public static void navegarWeb()
    {
        navigateTo(PropertyManager.getProperty("web.base.url"));
    }
    public static void completarUsuarioyContraseña(String usuario, String password)
    {
        setInput(Loginconstants.INPUT_USER_XPATH, usuario);
        setInput(Loginconstants.INPUT_PASSWORD_XPATH, password);
    }
    public static void clickBotonLogin()
    {
        click(Loginconstants.BUTTON_LOGIN_XPATH);
    }
    public static void verificarMensajeError(String mensaje)
    {
        String mensajeReal = getText(Loginconstants.BUTTON_ERROR_XPATH);
        Assert.assertTrue(mensajeReal.contains(mensaje),
                "El mensaje esperado no coincide.Esperado: "
                        + mensaje + "Encontrado: " + mensajeReal);
    }
}
