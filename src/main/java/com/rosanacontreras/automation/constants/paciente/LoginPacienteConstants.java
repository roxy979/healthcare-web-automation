package com.rosanacontreras.automation.constants.paciente;

public class LoginPacienteConstants {
    public static final String INPUT_EMAIL_XPATH = "xpath://ion-list//input[@type='email']";
    public static final String INPUT_PASSWORD_XPATH = "xpath://ion-list//input[@type='password']";
    public static final String BUTTON_LOGIN_XPATH = "xpath://ion-button[contains(.,'Iniciar sesión')]";
    public static final String ERROR_LOGIN_XPATH= "xpath://ion-text[contains(.,'Email o la contraseña incorrectos')]";
    public static final String ERROR_VALIDACION_XPATH= "xpath://ion-text[contains(@class,'_errorMessage')]";
    public static final String BUTTON_IMAG_XPATH= "xpath://*[name()='svg' and contains(@class,'cursor-pointer')]";

}

