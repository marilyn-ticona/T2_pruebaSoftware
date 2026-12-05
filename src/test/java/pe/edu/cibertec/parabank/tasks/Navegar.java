package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Navegación reutilizable por el menú lateral de ParaBank.
 * Usa esperas explícitas (WaitUntil) en lugar de pausas fijas.
 */
public class Navegar {

    public static Performable a(Target enlace, Target referencia) {
        return Task.where("{0} abre la opción de menú '" + enlace.getName() + "'",
                WaitUntil.the(enlace, isClickable()).forNoMoreThan(Duration.ofSeconds(20)),
                Click.on(enlace),
                WaitUntil.the(referencia, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private Navegar() {
    }
}
