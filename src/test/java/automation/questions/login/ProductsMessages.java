package automation.questions.login;

import automation.questions.common.ValidationText;
import automation.userInterfaces.ProductsPage;
import net.serenitybdd.screenplay.Question;

public class ProductsMessages {

    public static Question<String> screenTittle() {
        return ValidationText.of(ProductsPage.PRODUCTS_TITLE);
    }

}
