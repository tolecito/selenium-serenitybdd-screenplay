package automation.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClickElement implements Interaction {

    private final Target locator;

    public ClickElement(Target locator) {
        this.locator = locator;
    }

    public static ClickElement on(Target locator) {
        return instrumented(ClickElement.class, locator);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(this.locator)
        );
    }

}
