package automation.userInterfaces;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;

@DefaultUrl("https://www.saucedemo.com/v1/")
public class LoginPage extends PageObject {

    public static final Target USERNAME_FIELD = Target.the("Campo User")
            .located(By.id("user-name"));

    public static final Target PASSWORD_FIELD = Target.the("Campo Password")
            .located(By.id("password"));

    public static final Target LOGIN_BUTTON = Target.the("Boton Login")
            .located(By.id("login-button"));
}
