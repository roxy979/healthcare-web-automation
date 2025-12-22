package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import lippia.web.services.AgregarProductosService;
import lippia.web.services.CheckoutInformacionService;

public class CheckoutInformacionSteps extends PageSteps {

    @When("presiono el boton checkout")
    public void presionoElBotonCheckout()
    {
        AgregarProductosService.clickCheckout();
    }

    @And("^completo nombre (.*), apellido (.*) y CP (.*)$")
    public void completoCamposObligatorios(String nombre,String apellido,String cp)
    {
        CheckoutInformacionService.completocamposobligatorios(nombre,apellido,cp);
    }
}
