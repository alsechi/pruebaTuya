package co.tuya.automation.tasks;

import co.tuya.automation.pages.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.annotations.Step;;

/**
 * Task de Screenplay: Realiza el proceso de login en SwagLabs.
 *
 * Uso desde StepDefinitions:
 *   actor.attemptsTo(IniciarSesion.con("standard_user", "secret_sauce"));
 */
public class IniciarSesion implements Task {

    private final String usuario;
    private final String contrasena;

    public IniciarSesion(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    // Factory method (patrón Screenplay)
    public static IniciarSesion con(String usuario, String contrasena) {
        return Tasks.instrumented(IniciarSesion.class, usuario, contrasena);
    }

    @Override
    @Step("{0} inicia sesión con usuario '#usuario'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(usuario).into(LoginPage.CAMPO_USUARIO),
                Enter.theValue(contrasena).into(LoginPage.CAMPO_CONTRASENA),
                Click.on(LoginPage.BOTON_LOGIN)
        );
    }
}
