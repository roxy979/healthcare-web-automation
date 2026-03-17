package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Homeconstants;
import lippia.web.constants.LoginPacienteconstants;
import lippia.web.constants.Paxsconstants;
import org.testng.Assert;

public class PaxsService extends ActionManager {
    public static void HomePageDoctor(){
        waitPresence(Paxsconstants.TITLE_PAGE_MEDICO_XPATH);
        Assert.assertTrue(getText(Paxsconstants.TITLE_PAGE_MEDICO_XPATH).contains
                ("Pacientes"),"No se encontro pagina");
    }

    public static void buscarpaciente(String nombre){
        waitPresence(Paxsconstants.TITLE_PAGE_MEDICO_XPATH);
        waitPresence(Paxsconstants.INPUT_PACIENTE_XPATH);
        setInput(Paxsconstants.INPUT_PACIENTE_XPATH,nombre);

    }

    public static void presionarBotonExpediente(){

        click(Paxsconstants.BUTTON_EXPEDIENTE_XPATH);
    }
}
