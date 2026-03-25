package lippia.web.services.Paciente.CuentaUsuario;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.CuentaUsuario.LoginPacienteconstants;
import org.testng.Assert;


import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginPacienteService extends ActionManager {
    public static void navegarWeb(){

        navigateTo(PropertyManager.getProperty("web.base.url"));
    }

    public static void ingresarUsuarioyContraseña(String usuario,String password){
        click(LoginPacienteconstants.BUTTON_IMAG_XPATH);
        setInput(LoginPacienteconstants.INPUT_EMAIL_XPATH,usuario);
        setInput(LoginPacienteconstants.INPUT_PASSWORD_XPATH,password);
    }
    public static void presionarBottonLogin(){

        click(LoginPacienteconstants.BUTTON_LOGIN_XPATH);
    }
    public static void verificarMensajeError(String mensaje){
        String mensajeReal = getText(LoginPacienteconstants.ERROR_LOGIN_XPATH);
        Assert.assertTrue(mensajeReal.contains(mensaje), "El mensaje esperado no coincide" +
                ".Esperado:" + mensaje + "Encontrado: " + mensajeReal);
    }
    public static void mensajeErrorValidacion(String mensajeerror){

        waitPresence(LoginPacienteconstants.ERROR_VALIDACION_XPATH);

        String mensajeReal = getText(LoginPacienteconstants.ERROR_VALIDACION_XPATH);

        Assert.assertTrue(mensajeReal.contains(mensajeerror),
                "El mensaje de validacion no coincide. Esperado: " + mensajeerror +
                        " Encontrado: " + mensajeReal);
    }

}