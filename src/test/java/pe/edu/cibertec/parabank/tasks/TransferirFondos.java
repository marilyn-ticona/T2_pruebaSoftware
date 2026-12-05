package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuCuenta.TRANSFERENCIAS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.BOTON_TRANSFERIR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.CUENTA_DESTINO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.MONTO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.OPCIONES_CUENTA_DESTINO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.OPCIONES_CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.TITULO_RESULTADO;

/**
 * Transfiere un monto entre dos cuentas del cliente autenticado.
 */
public class TransferirFondos {

    public static Performable de(String cuentaOrigen, String cuentaDestino, String monto) {
        return Task.where("{0} transfiere $" + monto + " de la cuenta " + cuentaOrigen
                        + " a la cuenta " + cuentaDestino,
                Navegar.a(TRANSFERENCIAS, MONTO),
                WaitUntil.the(OPCIONES_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(20)),
                WaitUntil.the(OPCIONES_CUENTA_DESTINO, isPresent()).forNoMoreThan(Duration.ofSeconds(20)),
                SelectFromOptions.byValue(cuentaOrigen).from(CUENTA_ORIGEN),
                SelectFromOptions.byValue(cuentaDestino).from(CUENTA_DESTINO),
                Enter.theValue(monto).into(MONTO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private TransferirFondos() {
    }
}
