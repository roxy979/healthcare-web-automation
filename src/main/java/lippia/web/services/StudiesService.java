package lippia.web.services;

import com.crowdar.core.actions.WebActionManager;
import lippia.web.constants.Studiesconstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.crowdar.core.actions.ActionManager;

import java.io.File;

import static com.crowdar.core.actions.ActionManager.click;

public class StudiesService {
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
        input = WebActionManager.getElement(Studiesconstants.INPUT_BLOOD_UPLOAD_XPATH);
        String file = "src/test/Files/" + archivo;

        //WebElement inputFile = driver.findElement(By.xpath("//input[@type='file']"));
        //inputFile.sendKeys(file);
        String path = new File(file).getAbsolutePath();
        input.sendKeys(path);
        waitFor(30);
        System.out.println(file);
    }
    public static void clickCargarAnalisisOrina() {
        click(Studiesconstants.BUTTON_URINE_XPATH);
    }
    public static void uploadFileUrine(String archivo) {
        WebElement input;
        input = WebActionManager.getElement(Studiesconstants.INPUT_URINE_UPLOAD_XPATH);
        String file = "src/test/Files/" + archivo;

        //WebElement inputFile = driver.findElement(By.xpath("//input[@type='file']"));
        //inputFile.sendKeys(file);
        String path = new File(file).getAbsolutePath();
        input.sendKeys(path);
        waitFor(30);
        System.out.println(file);
    }


}
