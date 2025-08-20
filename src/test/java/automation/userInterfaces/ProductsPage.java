package automation.userInterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ProductsPage {

    public static final Target PRODUCTS_TITLE = Target.the("Titulo de pagina")
            //.located(By.className("Products"));
            .located(By.xpath("//*[@id=\"inventory_filter_container\"]/div"));
}
