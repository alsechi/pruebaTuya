package co.tuya.automation.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página de Inventario (catálogo de productos).
 */
public class InventoryPage {

    public static final Target TITULO_PRODUCTOS =
            Target.the("título de productos")
                    .located(By.className("product_label"));

    public static final Target LISTA_PRODUCTOS =
            Target.the("lista de productos")
                    .located(By.className("inventory_list"));

    public static final Target CONTADOR_CARRITO =
            Target.the("contador del carrito")
                    .located(By.className("shopping_cart_badge"));

    public static final Target ICONO_CARRITO =
            Target.the("ícono del carrito")
                    .located(By.className("shopping_cart_link"));

    public static final Target SELECTOR_ORDEN =
            Target.the("selector de orden")
                    .located(By.className("product_sort_container"));

    // Target dinámico: botón ADD TO CART por nombre de producto
    public static Target botonAgregarProducto(String nombreProducto) {
        return Target.the("botón agregar al carrito de '" + nombreProducto + "'")
                .located(By.xpath(
                        "//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']" +
                        "//button[contains(@class,'btn_primary')]"
                ));
    }

    // Target dinámico: botón REMOVE por nombre de producto
    public static Target botonRemoverProducto(String nombreProducto) {
        return Target.the("botón remover '" + nombreProducto + "' del carrito")
                .located(By.xpath(
                        "//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']" +
                        "//button[contains(@class,'btn_secondary')]"
                ));
    }

    // Target dinámico: enlace al producto por nombre
    public static Target enlaceProducto(String nombreProducto) {
        return Target.the("enlace al producto '" + nombreProducto + "'")
                .located(By.xpath("//div[contains(text(), '" + nombreProducto + "')]"));//div[@class='inventory_item_name' and text()='" + nombreProducto + "']"));
    }
}
