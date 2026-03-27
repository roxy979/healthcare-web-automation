package lippia.web.services.Paciente;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.Paciente.Studiesconstants;
import org.openqa.selenium.WebElement;
import java.io.File;


public class StudiesService extends ActionManager {
    public static void clickCargarAnalisisSangre() {
       click(Studiesconstants.BUTTON_BLOOD_XPATH);
    }
    public static void waitFor(long seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread was interrupted", e);
        }
    }
    public static void uploadFileBlood(String archivo) {
        WebElement input;
        input = getElement(Studiesconstants.INPUT_BLOOD_UPLOAD_XPATH);
        String file = "src/test/Files/" + archivo;
        String path = new File(file).getAbsolutePath();
        input.sendKeys(path);
        waitFor(30);
        System.out.println(file);

    }
    public static void SeleccionFechaAnalisis(String dia, String mes, String anio) {
        // normalizar
        dia = String.valueOf(Integer.parseInt(dia));
        mes = String.valueOf(Integer.parseInt(mes));

        // 1️⃣ esperar que el modal esté visible
        waitVisibility("xpath://ion-modal[contains(@class,'show-modal')]");

        // 2️⃣ armar locator
        String locator = String.format(Studiesconstants.DIA_FECHA_XPATH, dia, mes, anio);

        // 3️⃣ esperar que exista y esté visible
        waitPresence(locator);
        waitVisibility(locator);

        // 4️⃣ esperar un poco extra para animaciones de Ionic
        waitFor(1);

        // 5️⃣ click con Selenium normal
        click(locator);
    }
    public static void aceptoFechaSeleccionada(){
        waitClickable(Studiesconstants.BUTTON_FECHA_ACCEPT);
        click(Studiesconstants.BUTTON_FECHA_ACCEPT);
    }
}
