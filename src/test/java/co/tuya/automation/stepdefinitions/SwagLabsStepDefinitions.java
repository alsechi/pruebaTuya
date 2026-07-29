package co.tuya.automation.stepdefinitions;

import co.tuya.automation.pages.CartPage;
import co.tuya.automation.pages.InventoryPage;
import co.tuya.automation.pages.ProductPage;
import co.tuya.automation.questions.ElCatalogoDeProdutos;
import co.tuya.automation.questions.ElTextoDelElemento;
import co.tuya.automation.tasks.AgregarProductoAlCarrito;
import co.tuya.automation.tasks.IniciarSesion;
import co.tuya.automation.tasks.RealizarCheckout;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.ensure.Ensure;
import io.cucumber.java.Before;
import org.junit.jupiter.api.BeforeEach;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class SwagLabsStepDefinitions {

    private static final String ACTOR = "usuario";

    // ── Setup ────────────────────────────────────────────────────────────────

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    // ── Dado / Given ─────────────────────────────────────────────────────────

    @Dado("que el usuario está en la página de login de SwagLabs")
    public void elUsuarioEstaEnLaPaginaDeLogin() {
        OnStage.theActorCalled(ACTOR)
                .wasAbleTo(net.serenitybdd.screenplay.actions.Open.url("https://www.saucedemo.com/v1/"));
    }

    // ── Cuando / When ────────────────────────────────────────────────────────

    @Cuando("el usuario ingresa el usuario {string} y la contraseña {string}")
    public void elUsuarioIngresaCredenciales(String usuario, String contrasena) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(IniciarSesion.con(usuario, contrasena));
    }

    @Cuando("hace clic en el botón de login")
    public void haceClicEnBotonLogin() {
        // El clic ya está incluido en la Task IniciarSesion
        // Este paso es decorativo para el lenguaje Gherkin
    }

    @Cuando("hace clic en el producto {string}")
    public void haceClicEnElProducto(String nombreProducto) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(InventoryPage.enlaceProducto(nombreProducto)));
    }

    @Cuando("agrega al carrito el producto {string}")
    public void agregaAlCarritoElProducto(String nombreProducto) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(AgregarProductoAlCarrito.llamado(nombreProducto));
    }

    @Cuando("remueve del carrito el producto {string}")
    public void remuevDelCarritoElProducto(String nombreProducto) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(InventoryPage.botonRemoverProducto(nombreProducto)));
    }

    @Cuando("hace clic en el ícono del carrito")
    public void haceClicEnElIconoDelCarrito() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(InventoryPage.ICONO_CARRITO));
    }

    @Cuando("procede al checkout")
    public void procedeAlCheckout() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CartPage.BOTON_CHECKOUT));
    }

    @Cuando("ingresa los datos de envío con nombre {string}, apellido {string} y código postal {string}")
    public void ingresaDatosDeEnvio(String nombre, String apellido, String codigoPostal) {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Enter.theValue(nombre).into(CartPage.CAMPO_NOMBRE),
                        Enter.theValue(apellido).into(CartPage.CAMPO_APELLIDO),
                        Enter.theValue(codigoPostal).into(CartPage.CAMPO_CODIGO_POSTAL)
                );
    }

    @Cuando("hace clic en continuar")
    public void haceClicEnContinuar() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CartPage.BOTON_CONTINUAR));
    }

    @Cuando("finaliza la compra")
    public void finalizaLaCompra() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(Click.on(CartPage.BOTON_FINALIZAR));
    }

    // ── Entonces / Then ──────────────────────────────────────────────────────

    @Entonces("debería ver el catálogo de productos")
    public void deberiaVerElCatalogoDeProdutos() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(ElCatalogoDeProdutos.estaVisible(), is(true)));
    }

    @Entonces("debería ver el nombre del producto {string}")
    public void deberiaVerElNombreDelProducto(String nombreEsperado) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(ProductPage.NOMBRE_PRODUCTO),
                        equalTo(nombreEsperado)
                ));
    }

    @Entonces("debería ver el precio {string}")
    public void deberiaVerElPrecio(String precioEsperado) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(ProductPage.PRECIO_PRODUCTO),
                        equalTo(precioEsperado)
                ));
    }

    @Entonces("debería ver una descripción del producto no vacía")
    public void deberiaVerUnaDescripcionNoVacia() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(ProductPage.DESCRIPCION_PRODUCTO),
                        not(emptyOrNullString())
                ));
    }

    @Entonces("debería ver {int} productos en el carrito")
    public void deberiaVerProductosEnElCarrito(int cantidadEsperada) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(InventoryPage.CONTADOR_CARRITO),
                        equalTo(String.valueOf(cantidadEsperada))
                ));
    }

    @Entonces("el contador del carrito debería mostrar {string}")
    public void elContadorDelCarritoDeberiaMostrar(String valor) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(InventoryPage.CONTADOR_CARRITO),
                        equalTo(valor)
                ));
    }

    @Entonces("el contador del carrito no debería ser visible")
    public void elContadorNoDeberiaSerVisible() {
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Ensure.that(InventoryPage.CONTADOR_CARRITO).isNotDisplayed()
                );
    }

    @Entonces("debería ver el resumen de la compra")
    public void deberiaVerElResumenDeLaCompra() {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElCatalogoDeProdutos.estaVisible(),
                        is(false) // ya no estamos en el catálogo
                ));
        // Verifica que el resumen del carrito sea visible
        OnStage.theActorInTheSpotlight()
                .attemptsTo(
                        Ensure.that(CartPage.TOTAL_PRECIO).isDisplayed()
                );
    }

    @Entonces("debería ver el mensaje de confirmación {string}")
    public void deberiaVerElMensajeDeConfirmacion(String mensajeEsperado) {
        OnStage.theActorInTheSpotlight()
                .should(seeThat(
                        ElTextoDelElemento.en(CartPage.MENSAJE_CONFIRMACION),
                        equalTo(mensajeEsperado)
                ));
    }
}
