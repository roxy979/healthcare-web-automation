package lippia.web.constants.Paciente;

public class TriageConstants {
    public static final String BOTON_EMPEZAR_TRIAGE = "xpath://*[@id=\"homePage\"]/ion-content/div/div[1]/div[5]/div[1]/span[2]";
    public static final String BOTON_CONTINUAR_TRIAGE = "xpath:(//div[contains(@class,'stickyFooter')][.//a[normalize-space()='Hacerlo más tarde'] and .//a[normalize-space()='Reiniciar formulario']]//ion-button[@id='triage-submit' and normalize-space()='Continuar'])[last()]";
    public static final String BOTON_CONTINUAR2_TRIAGE = "xpath:(//ion-button[@id='triage-submit' and normalize-space()='Continuar'])[last()]\n";
    public static final String BOTON_COMENZAR_TRIAGE = "xpath://ion-button[normalize-space()='Comenzar']";
    public static final String BOTON_SIGUIENTE_TRIAGE = "xpath:(//ion-button[normalize-space(.)='Siguiente'])[last()]";
    public static final String BOTON_VER_PROYECCION_TRIAGE = "xpath://ion-button[normalize-space()='Ver proyeccion']";
    public static final String CAMPO_ALTURA_TRIAGE = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div/ion-content/div/div[1]/div[3]/div[1]/input";
    public static final String CAMPO_PESO_TRIAGE = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div/ion-content/div/div[1]/div[3]/div[2]/input";
    public static final String OPCION_PROVINCIA = "xpath://*[contains(normalize-space(), '%s')]/ancestor::*[self::ion-item or self::div][1]";

    public static final String OPCION_PROVINCIA_CABA = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[3]/ion-content/div/div[1]/div[3]/div[1]/div[1]/div/ion-label";
    public static final String OPCION_PROVINCIA_AMBA_ZN = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[3]/ion-content/div/div[1]/div[3]/div[2]/div[1]/div/ion-label";
    public static final String OPCION_PROVINCIA_AMBA_ZS = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[3]/ion-content/div/div[1]/div[3]/div[3]/div[1]/div/ion-label";
    public static final String OPCION_PROVINCIA_MENDOZA = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[3]/ion-content/div/div[1]/div[3]/div[4]";
    public static final String OPCION_SEXO_M = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[4]/ion-content/div/div[1]/div[3]/div[2]/div[1]/div/ion-label";
    public static final String OPCION_SEXO_F = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[4]/ion-content/div/div[1]/div[3]/div[1]";
    public static final String OPCION_CONDICIONES = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[6]/ion-content/div/div[1]/div[3]/div[13]/div[1]/div/ion-label";
    public static final String OPCION_SALUD_MENTAL = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[7]/ion-content/div/div[1]/div[3]/div[6]";
    public static final String TITULO_EXITOSO_TRIAGE = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[8]/ion-content/div/div[1]/div[2]/p";
    public static final String TITULO_PREGUNTA_PROVINCIA_TRIAGE = "xpath://*[@id=\"root\"]/ion-app/ion-router-outlet/ion-router-outlet/div[2]/ion-content/div/div[1]/div[2]/h1";

}

