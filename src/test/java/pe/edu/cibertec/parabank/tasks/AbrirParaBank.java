package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO_LOGIN;

public class AbrirParaBank {

    public static Performable enLaPaginaPrincipal() {
        return Task.where("{0} abre la página principal de ParaBank",
                Open.browserOn().thePageNamed("home.page"),
                WaitUntil.the(TITULO_LOGIN, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private AbrirParaBank() {
    }
}
