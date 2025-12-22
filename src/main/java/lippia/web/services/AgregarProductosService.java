package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.AgregarProductosConstants;
import lippia.web.constants.SuCarritoconstants;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class AgregarProductosService extends ActionManager {
        private static List<String> productosSeleccionados = new ArrayList<>();
        public static void verificarHomePage()
        {
            waitPresence(AgregarProductosConstants.TITLE_PAGE_XPATH);
            Assert.assertTrue(getText(AgregarProductosConstants.TITLE_PAGE_XPATH).contains
                            ("Products"), "No se encontro la home de productos");
        }
        public static void agregoproductoalcarrito(String nombreProducto)
        {
            String producto = nombreProducto.toLowerCase().replace(" ", "-");
            String xpath = AgregarProductosConstants.ADD_PRODUCT_XPATH.replace("%s", producto);
            waitPresence(xpath);
            click(xpath);
            productosSeleccionados.add(nombreProducto);
        }
        public static void verificarContadorDelCarrito(int cantidadEsperada)
        {
            waitPresence(AgregarProductosConstants.CART_BADGE_PATH);
            int cantidadReal = Integer.parseInt(getText(AgregarProductosConstants.CART_BADGE_PATH));
            Assert.assertEquals(cantidadReal, cantidadEsperada,
                    "Cantidad incorrecta en el contador del carrito");
        }
        public static void irAlCarrito()
        {
            click(AgregarProductosConstants.BUTTON_CART);
            waitPresence(SuCarritoconstants.CART_TITLE);
            Assert.assertTrue(getText(SuCarritoconstants.CART_TITLE)
                    .contains("Your Cart"), "No se encontro la pagina");
            List<WebElement> productos = getElements(SuCarritoconstants.CART_PRODUCT_NAMES);
             boolean backpackEncontrado = false;
             boolean jacketEncontrado = false;

            for (WebElement producto : productos)
            {
                String nombre = producto.getText();

                if (nombre.equals("Sauce Labs Backpack"))
                {
                 backpackEncontrado = true;
                }
                if (nombre.equals("Sauce Labs Fleece Jacket"))
                {
                    jacketEncontrado = true;
                }
            }
            Assert.assertTrue(backpackEncontrado,
                "No esta el producto Sauce Labs Backpack en el carrito");
            Assert.assertTrue(jacketEncontrado,
                "No esta el producto Sauce Labs Fleece Jacket en el carrito");
        }

        public static void clickCheckout() {
        click(AgregarProductosConstants.BUTTON_CART);
        waitPresence(SuCarritoconstants.CART_TITLE);
        waitPresence(SuCarritoconstants.CHECKOUT_BUTTON);
        click(SuCarritoconstants.CHECKOUT_BUTTON);
        }
}




