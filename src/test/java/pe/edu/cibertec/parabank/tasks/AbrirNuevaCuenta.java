package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.SelectedValue;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuCuenta.ABRIR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.BOTON_ABRIR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.NUMERO_NUEVA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.OPCIONES_CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.TIPO_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.TITULO_RESULTADO;

/**
 * Abre una nueva cuenta eligiendo el tipo (CHECKING/SAVINGS) y financiándola
 * desde la cuenta principal del cliente.
 *
 * Guarda en la memoria del actor:
 *   - CUENTA_PRINCIPAL: número de la cuenta desde la que se financia.
 *   - NUEVA_CUENTA: número de la cuenta recién creada.
 */
public class AbrirNuevaCuenta {

    public static Performable deTipo(String tipo) {
        return Task.where("{0} abre una nueva cuenta de tipo " + tipo, actor -> {
            actor.attemptsTo(
                    Navegar.a(ABRIR_CUENTA, TIPO_CUENTA),
                    WaitUntil.the(OPCIONES_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(20)),
                    SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA)
            );

            String cuentaPrincipal = SelectedValue.of(CUENTA_ORIGEN).answeredBy(actor);
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);

            actor.attemptsTo(
                    SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_ORIGEN),
                    Click.on(BOTON_ABRIR),
                    WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
            );

            String nuevaCuenta = Text.of(NUMERO_NUEVA_CUENTA).answeredBy(actor);
            actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
        });
    }

    private AbrirNuevaCuenta() {
    }
}
