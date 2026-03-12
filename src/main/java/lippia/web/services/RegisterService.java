package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.Actions.CustomWebActionManager;
import lippia.web.constants.RegisterConstants;
import org.testng.Assert;

public class RegisterService extends ActionManager {
    public static void clickBotonPageLogin(){
        waitPresence(RegisterConstants.BUTTON_PAGE_LOGIN_XPATH).isDisplayed();
        click(RegisterConstants.BUTTON_PAGE_LOGIN_XPATH);
    }
    public static void clickBotonRegistrar(String textoBoton) {
        CustomWebActionManager.clickButtonByText(textoBoton);
    }
    public static void clickBotonCrearCuenta() {
        click(RegisterConstants.BUTTON_PAGE_LOGIN_XPATH);
    }

    public static void setCampoMail(String mail){
        waitPresence(RegisterConstants.EMAIL_FIELD_XPATH).isDisplayed();
        setInput(RegisterConstants.EMAIL_FIELD_XPATH, mail);
    }
    public static void setCampoPass(String pass){
        waitPresence(RegisterConstants.PASSWORD_FIELD_XPATH).isDisplayed();
        setInput(RegisterConstants.PASSWORD_FIELD_XPATH, pass);
    }
    public static void visualizarPagTriage(){
        Assert.assertTrue(waitPresence(RegisterConstants.TITLE_TRIAGE_XPATH).isDisplayed(),"El usuario no visualiza la pagina del triage");
    }

}
