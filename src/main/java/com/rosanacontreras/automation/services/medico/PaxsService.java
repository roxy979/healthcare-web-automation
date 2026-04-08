package com.rosanacontreras.automation.services.medico;

import com.crowdar.core.actions.ActionManager;
import com.rosanacontreras.automation.constants.medico.PaxsConstants;
import org.testng.Assert;

public class PaxsService extends ActionManager {
    public static void HomePageDoctor(){
        waitPresence(PaxsConstants.TITLE_PAGE_MEDICO_XPATH);
        Assert.assertTrue(getText(PaxsConstants.TITLE_PAGE_MEDICO_XPATH).contains
                ("Pacientes"),"No se encontro pagina");
    }
    public static void buscarpaciente(String nombre){
        waitPresence(PaxsConstants.TITLE_PAGE_MEDICO_XPATH);
        waitPresence(PaxsConstants.INPUT_PACIENTE_XPATH);
        setInput(PaxsConstants.INPUT_PACIENTE_XPATH,nombre);
    }
    public static void presionarBotonExpediente(){
        click(PaxsConstants.BUTTON_EXPEDIENTE_XPATH);
    }
    public static void pacienteInexistente() {
        Assert.assertTrue(
                getElements(PaxsConstants.FILA_PACIENTE_XPATH).isEmpty(),
                "Se encontraron pacientes cuando la búsqueda debería estar vacía"
        );
    }
}
