package co.tuya.automation.tasks;

import co.tuya.automation.pages.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.annotations.Step;;

/**
 * Task de Screenplay: Realiza el proceso de checkout completo.
 *
 * Uso:
 *   actor.attemptsTo(RealizarCheckout.con("Juan", "QA", "05001"));
 */
public class RealizarCheckout implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public RealizarCheckout(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }

    public static RealizarCheckout con(String nombre, String apellido, String codigoPostal) {
        return Tasks.instrumented(RealizarCheckout.class, nombre, apellido, codigoPostal);
    }

    @Override
    @Step("{0} realiza el checkout con nombre '#nombre #apellido'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Paso 1: ir al checkout
                Click.on(CartPage.BOTON_CHECKOUT),
                // Paso 2: llenar datos de envío
                Enter.theValue(nombre).into(CartPage.CAMPO_NOMBRE),
                Enter.theValue(apellido).into(CartPage.CAMPO_APELLIDO),
                Enter.theValue(codigoPostal).into(CartPage.CAMPO_CODIGO_POSTAL),
                Click.on(CartPage.BOTON_CONTINUAR)
        );
    }
}
