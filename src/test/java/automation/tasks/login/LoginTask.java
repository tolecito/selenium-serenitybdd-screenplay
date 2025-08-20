package automation.tasks.login;

import automation.interactions.ClickElement;
import automation.userInterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.SendKeys;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LoginTask implements Task {

    private final String username;
    private final String password;

    public LoginTask(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static LoginTask withCredentials(String username, String password) {
        return instrumented(LoginTask.class, username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                ClickElement.on(LoginPage.USERNAME_FIELD),
                SendKeys.of(username).into(LoginPage.USERNAME_FIELD),
                ClickElement.on(LoginPage.PASSWORD_FIELD),
                SendKeys.of(password).into(LoginPage.PASSWORD_FIELD),
                ClickElement.on(LoginPage.LOGIN_BUTTON)
        );

    }
}
