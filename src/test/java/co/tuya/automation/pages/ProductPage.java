package co.tuya.automation.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página de detalle de producto.
 */
public class ProductPage {

    public static final Target NOMBRE_PRODUCTO =
            Target.the("nombre del producto")
                    .located(By.className("inventory_details_name"));

    public static final Target PRECIO_PRODUCTO =
            Target.the("precio del producto")
                    .located(By.className("inventory_details_price"));

    public static final Target DESCRIPCION_PRODUCTO =
            Target.the("descripción del producto")
                    .located(By.className("inventory_details_desc"));

    public static final Target BOTON_AGREGAR_CARRITO =
            Target.the("botón agregar al carrito en detalle")
                    .located(By.cssSelector(".btn_primary.btn_inventory"));
}
