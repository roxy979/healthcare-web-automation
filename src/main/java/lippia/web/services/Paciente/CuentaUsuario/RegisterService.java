package lippia.web.services.Paciente.CuentaUsuario;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.CuentaUsuario.LoginPacienteconstants;
import lippia.web.constants.Paciente.CuentaUsuario.RegisterConstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class RegisterService extends ActionManager{
    public static void clickBotonPageLogin(){
        waitPresence(RegisterConstants.BUTTON_PAGE_LOGIN_XPATH).isDisplayed();
        click(RegisterConstants.BUTTON_PAGE_LOGIN_XPATH);
    }
    public static void clickBotonRegistrar(){
        waitPresence(RegisterConstants.BUTTON_REGISTER_XPATH).isDisplayed();
        click(RegisterConstants.BUTTON_REGISTER_XPATH);
    }
    public static void clickBotonCrearCuenta() {
        waitPresence(RegisterConstants.BUTTON_CREATE_ACCOUNT_XPATH);
        click(RegisterConstants.BUTTON_CREATE_ACCOUNT_XPATH);
    }
    public static void clickBotonAcceder() {
        waitPresence(LoginPacienteconstants.BUTTON_IMAG_XPATH);
        click(LoginPacienteconstants.BUTTON_IMAG_XPATH);
    }


    public static void setCampoMail(String mail){
        waitPresence(RegisterConstants.EMAIL_FIELD_XPATH).isDisplayed();
        setInput(RegisterConstants.EMAIL_FIELD_XPATH, mail);
    }
    public static void setCampoPass(String pass){
        waitPresence(RegisterConstants.PASSWORD_FIELD_XPATH).isDisplayed();
        setInput(RegisterConstants.PASSWORD_FIELD_XPATH, pass);
    }
    public static void visualizarHomePage() {
        WebElement element = waitPresence(RegisterConstants.TITLE_HOME_PAGE_XPATH);
        Assert.assertTrue(element.isDisplayed(),"El usuario no se encuentra en la home page");
    }

    public static void verificarLeyenda(String pLeyenda) {
        WebElement element = waitPresence(RegisterConstants.ERROR_MESSAGES_XPATH);

        Assert.assertTrue(element.isDisplayed(), "El mensaje no está visible");

        Assert.assertEquals(
                element.getText().trim(),
                pLeyenda.trim(),
                "El mensaje no es el esperado"
        );
    }
}
