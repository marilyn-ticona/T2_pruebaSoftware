package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.ENLACE_REGISTRO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

public class IrAlRegistro {

    public static Performable desdeLaPaginaPrincipal() {
        return Task.where("{0} entra al formulario de registro",
                Click.on(ENLACE_REGISTRO),
                WaitUntil.the(TITULO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private IrAlRegistro() {
    }
}
