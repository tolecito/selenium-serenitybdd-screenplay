package automation.tasks.common;

import automation.userInterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class OpenTheWeb implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().the(LoginPage.class)
        );
    }

    public static OpenTheWeb onLoginPage() {
        return new OpenTheWeb();
        //return Task.instrumented(OpenTheWeb.class);
    }

}
