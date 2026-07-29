package co.tuya.automation.tasks;

import co.tuya.automation.pages.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.annotations.Step;;

/**
 * Task de Screenplay: Agrega un producto al carrito desde el catálogo.
 *
 * Uso:
 *   actor.attemptsTo(AgregarProductoAlCarrito.llamado("Sauce Labs Backpack"));
 */
public class AgregarProductoAlCarrito implements Task {

    private final String nombreProducto;

    public AgregarProductoAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public static AgregarProductoAlCarrito llamado(String nombreProducto) {
        return Tasks.instrumented(AgregarProductoAlCarrito.class, nombreProducto);
    }

    @Override
    @Step("{0} agrega al carrito el producto '#nombreProducto'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryPage.botonAgregarProducto(nombreProducto))
        );
    }
}
