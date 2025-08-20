package automation.stepDefinitions;

import automation.questions.login.ProductsMessages;
import automation.tasks.common.OpenTheWeb;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static automation.tasks.login.LoginTask.withCredentials;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class LoginStepDefinitions {

    @Given("que el usuario abre el sitio web")
    public void queElUsuarioAbreElSitioWeb() {
        // Implementa aquí la lógica para abrir la app
        OnStage.theActorCalled("usuario");
        OnStage.theActorInTheSpotlight().attemptsTo(OpenTheWeb.onLoginPage());
    }

    @When("el usuario inicia sesion con las credenciales {string} y {string}")
    public void elUsuarioSeLoguea(String user, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                withCredentials(user, password)
        );
    }

    @Then("deberia ver el mensaje {string}")
    public void deberiaVerMensaje(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ProductsMessages.screenTittle(), containsString(mensajeEsperado))
        );
    }

}
