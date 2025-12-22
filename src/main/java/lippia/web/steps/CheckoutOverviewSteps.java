package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lippia.web.services.CheckoutOverviewService;

public class CheckoutOverviewSteps extends PageSteps {

    @And("visualizo los productos por adquirir")
    public void visualizoLosProductosPorAdquirir()
    {
        CheckoutOverviewService.visualizoLosProductosPorAdquirir();
    }

    @Then("verifico que he finalizo la compra")
    public void verificoQueHeFinalizadoLaCompra()
    {
        CheckoutOverviewService.finalizoLaCompra();
    }
}
