package co.tuya.automation.questions;

import co.tuya.automation.pages.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * Question de Screenplay: Verifica si el catálogo de productos es visible.
 *
 * Uso:
 *   actor.should(seeThat(ElCatalogoDeProdutos.estaVisible(), is(true)));
 */
public class ElCatalogoDeProdutos implements Question<Boolean> {

    public static ElCatalogoDeProdutos estaVisible() {
        return new ElCatalogoDeProdutos();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return InventoryPage.LISTA_PRODUCTOS.resolveFor(actor).isVisible();
    }
}
