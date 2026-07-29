package co.tuya.automation.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Localizadores de la página del carrito y checkout.
 */
public class CartPage {

    // ── Carrito ──────────────────────────────────────────────────────────────
    public static final Target ITEMS_EN_CARRITO =
            Target.the("ítems en el carrito")
                    .located(By.className("cart_item"));

    public static final Target BOTON_CHECKOUT =
            Target.the("botón de checkout")
                    .located(By.className("checkout_button"));

    // ── Checkout - Paso 1: Datos de envío ────────────────────────────────────
    public static final Target CAMPO_NOMBRE =
            Target.the("campo de nombre")
                    .located(By.id("first-name"));

    public static final Target CAMPO_APELLIDO =
            Target.the("campo de apellido")
                    .located(By.id("last-name"));

    public static final Target CAMPO_CODIGO_POSTAL =
            Target.the("campo de código postal")
                    .located(By.id("postal-code"));

    public static final Target BOTON_CONTINUAR =
            Target.the("botón continuar")
                    .located(By.cssSelector(".btn_primary.cart_button"));

    // ── Checkout - Paso 2: Resumen ────────────────────────────────────────────
    public static final Target RESUMEN_ITEMS =
            Target.the("resumen de ítems")
                    .located(By.className("cart_item"));

    public static final Target TOTAL_PRECIO =
            Target.the("total del precio")
                    .located(By.className("summary_total_label"));

    public static final Target BOTON_FINALIZAR =
            Target.the("botón finalizar compra")
                    .located(By.className("btn_action"));

    // ── Confirmación ──────────────────────────────────────────────────────────
    public static final Target MENSAJE_CONFIRMACION =
            Target.the("mensaje de confirmación")
                    .located(By.className("complete-header"));

    public static final Target ERROR_CHECKOUT =
            Target.the("mensaje de error en checkout")
                    .located(By.cssSelector("[data-test='error']"));
}
