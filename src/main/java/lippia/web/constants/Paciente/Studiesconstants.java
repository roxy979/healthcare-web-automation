package lippia.web.constants.Paciente;

public class Studiesconstants {
    public static final String BUTTON_BLOOD_XPATH ="xpath://h3[contains(.,'Análisis de Sangre')]/following::ion-button[1]";

    public static final String INPUT_BLOOD_UPLOAD_XPATH ="xpath://div[.//h3[contains(.,'Análisis de Sangre')]]//input[@type='file']";

    public static final String DIA_FECHA_XPATH =
            "xpath://ion-modal[contains(@class,'show-modal')]//ion-datetime//div[@class='calendar-day-wrapper']/button[@data-day='%s' and @data-month='%s' and @data-year='%s']";
    public static final String BUTTON_FECHA_ACCEPT = "confirm-button";
}
