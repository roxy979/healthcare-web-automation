package lippia.web.services;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Loginconstants;
import org.testng.Assert;


import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginService extends ActionManager {
    public static void navegarWeb(){

        navigateTo(PropertyManager.getProperty("web.base.url"));
    }
    public static void navegarWeb2(){

        navigateTo(PropertyManager.getProperty("web.base.url2"));
    }
    public static void ingresarUsuarioyContraseña(String usuario,String password){
        setInput(Loginconstants.INPUT_EMAIL_XPATH,usuario);
        setInput(Loginconstants.INPUT_PASSWORD_XPATH,password);
    }
    public static void presionarBottonLogin(){

        click(Loginconstants.BUTTON_LOGIN_XPATH);
    }
    public static void verificarMensajeError(String mensaje){
        String mensajeReal = getText(Loginconstants.ERROR_LOGIN_XPATH);
        Assert.assertTrue(mensajeReal.contains(mensaje), "El mensaje esperado no coincide" +
                ".Esperado:" + mensaje + "Encontrado: " + mensajeReal);
    }

}