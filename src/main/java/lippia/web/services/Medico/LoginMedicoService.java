package lippia.web.services.Medico;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Medico.LoginMedicoconstants;
import org.testng.Assert;

import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginMedicoService extends ActionManager {
    public static void navegarWeb2(){

        navigateTo(PropertyManager.getProperty("web.base.url2"));
    }
    public static void ingresocredencialesMedico(String usuario,String password){
        setInput(LoginMedicoconstants.INPUT_EMAIL_MEDICO_XPATH,usuario);
        setInput(LoginMedicoconstants.INPUT_PASSWORD_MEDICO_XPATH,password);
    }
    public static void presionarBottonLoginMedico(){
        click(LoginMedicoconstants.BUTTON_LOGIN_MEDICO_XPATH);
    }

    public static void mensajeErrormedico(String mensajeerror){

        waitPresence(LoginMedicoconstants.TOAST_ERROR);

        String mensajeReal = getText(LoginMedicoconstants.TOAST_ERROR);

        Assert.assertTrue(mensajeReal.contains(mensajeerror),
                "El mensaje esperado no coincide. Esperado: " + mensajeerror +
                        " Encontrado: " + mensajeReal);
    }
    public static void mensajeErrorValidacion(String mensajeerror){

        waitPresence(LoginMedicoconstants.ERROR_VALIDACION_XPATH);

        String mensajeReal = getText(LoginMedicoconstants.ERROR_VALIDACION_XPATH);

        Assert.assertTrue(mensajeReal.contains(mensajeerror),
                "El mensaje de validacion no coincide. Esperado: " + mensajeerror +
                        " Encontrado: " + mensajeReal);
    }

}