package pe.edu.cibertec.parabank.interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EscribirSiHayValor {

    public static Performable en(Target campo, String valor) {
        return Check.whether(!valor.isBlank())
                .andIfSo(
                        WaitUntil.the(campo, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                        Enter.theValue(valor).into(campo)
                );
    }

    private EscribirSiHayValor() {
    }
}
