package co.tuya.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

/**
 * Question de Screenplay: Obtiene el texto visible de un elemento de la UI.
 *
 * Uso:
 *   actor.should(seeThat(ElTextoDelElemento.en(ProductPage.NOMBRE_PRODUCTO), equalTo("Sauce Labs Backpack")));
 */
public class ElTextoDelElemento implements Question<String> {

    private final Target target;

    public ElTextoDelElemento(Target target) {
        this.target = target;
    }

    public static ElTextoDelElemento en(Target target) {
        return new ElTextoDelElemento(target);
    }

    @Override
    public String answeredBy(Actor actor) {
        return target.resolveFor(actor).getText().trim();
    }
}
