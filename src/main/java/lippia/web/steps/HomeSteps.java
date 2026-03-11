package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Then;
import lippia.web.services.HomeService;

public class HomeSteps extends PageSteps {
    @Then("verifico que estoy en la homepage")
    public void verificoQueEstoyEnLaHomepage(){
        HomeService.verificarHomePage();
    }
}
