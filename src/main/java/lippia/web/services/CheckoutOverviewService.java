package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.CheckoutOverviewConstants;
import lippia.web.constants.PagoRealizadoConstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class CheckoutOverviewService extends ActionManager {
    public static void visualizoLosProductosPorAdquirir()
    {
        waitPresence(CheckoutOverviewConstants.PRODUCT_SELECTED_TITLE);
        Assert.assertTrue(
                getText(CheckoutOverviewConstants.PRODUCT_SELECTED_TITLE)
                        .contains("Checkout: Overview"),
                "No se encontro la pagina Checkout Overview"
        );

        List<WebElement> productos = getElements(
                CheckoutOverviewConstants.OVERVIEW_PRODUCT_NAMES);

        boolean backpack = false;
        boolean jacket = false;

        for (WebElement producto : productos)
        {
            String nombre = producto.getText();

            if (nombre.equals("Sauce Labs Backpack"))
                backpack = true;

            if (nombre.equals("Sauce Labs Fleece Jacket"))
                jacket = true;
        }

        Assert.assertTrue(backpack,
                "No se encontro Sauce Labs Backpack en Checkout Overview");
        Assert.assertTrue(jacket,
                "No se encontro Sauce Labs Fleece Jacket en Checkout Overview");

        click(CheckoutOverviewConstants.BUTTON_FINISH);
    }
    public static void finalizoLaCompra ()
    {
        waitPresence(PagoRealizadoConstants.CHECKOUT_PAID_TITLE);
        Assert.assertEquals(
                getText(PagoRealizadoConstants.SUCCESSFUL_PURCHASE),
                "Thank you for your order!",
                "No se visualiza mensaje de compra exitosa");
        waitPresence(PagoRealizadoConstants.BUTTON_RETURN);
    }
}



