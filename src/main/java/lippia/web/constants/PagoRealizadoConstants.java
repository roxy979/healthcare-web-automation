package lippia.web.constants;

public class PagoRealizadoConstants {
    public static final String CHECKOUT_PAID_TITLE =
            "xpath://span[@data-test='title' and contains(text(),'Complete!')]";
    public static final String BUTTON_RETURN =
            "xpath://button[@data-test='back-to-products']";
    public static final String SUCCESSFUL_PURCHASE = "xpath://h2[@data-test='complete-header' and text()='Thank you for your order!']";
}

