package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.AgregarProductosService;

public class AgregarProductosSteps extends PageSteps {

    @And("^verifico que estoy en la homepage$")
    public void verificoQueEstoyEnLaHomepage()
    {
        AgregarProductosService.verificarHomePage();
    }

    @And("^realizo click en el boton add to cart del producto (.*)$")
    public void realizoClicEnElBotonAddToCartDelProducto(String producto)
    {
        AgregarProductosService.agregoproductoalcarrito(producto);
    }

    @When("^visualizo que el contador del carrito tiene valor (\\d+)$")
    public void visualizoQueElContadorDelCarritoTieneValor(int numero)
    {
        AgregarProductosService.verificarContadorDelCarrito(numero);
    }

    @Then("^verifico que el carrito contiene los productos seleccionados$")
    public void verificoQueElCarritoContieneLosProductosSeleccionados()
    {
        AgregarProductosService.irAlCarrito();
    }
}
