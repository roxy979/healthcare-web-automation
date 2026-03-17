package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.RegisterConstants;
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

    public static void verificarLeyenda(String pLeyenda){
        waitPresence(RegisterConstants.TITLE_ERROR_MESSAGE_XPATH).isDisplayed();
        junit.framework.Assert.assertEquals("El mensaje no es el esperado", pLeyenda, getElement(RegisterConstants.TITLE_ERROR_MESSAGE_XPATH).getText());
    }
}
