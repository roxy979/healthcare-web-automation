package com.rosanacontreras.automation.services.paciente;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import com.rosanacontreras.automation.constants.paciente.LoginPacienteConstants;
import org.testng.Assert;
import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginPacienteService extends ActionManager {
    public static void navegarWeb(){
        navigateTo(PropertyManager.getProperty("web.base.url"));
    }

    public static void ingresarUsuarioyContraseña(String usuario,String password){
        click(LoginPacienteConstants.BUTTON_IMAG_XPATH);
        setInput(LoginPacienteConstants.INPUT_EMAIL_XPATH,usuario);
        setInput(LoginPacienteConstants.INPUT_PASSWORD_XPATH,password);
    }
    public static void presionarBottonLogin(){

        click(LoginPacienteConstants.BUTTON_LOGIN_XPATH);
    }
    public static void verificarMensajeError(String mensaje){
        String mensajeReal = getText(LoginPacienteConstants.ERROR_LOGIN_XPATH);
        Assert.assertTrue(mensajeReal.contains(mensaje), "El mensaje esperado no coincide" +
                ".Esperado:" + mensaje + "Encontrado: " + mensajeReal);
    }
    public static void mensajeErrorValidacion(String mensajeerror){

        waitPresence(LoginPacienteConstants.ERROR_VALIDACION_XPATH);
        String mensajeReal = getText(LoginPacienteConstants.ERROR_VALIDACION_XPATH);
        Assert.assertTrue(mensajeReal.contains(mensajeerror),
                "El mensaje de validacion no coincide. Esperado: " + mensajeerror +
                        " Encontrado: " + mensajeReal);
    }
}