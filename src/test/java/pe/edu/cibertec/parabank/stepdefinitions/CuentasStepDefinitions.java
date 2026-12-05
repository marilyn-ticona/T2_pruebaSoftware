package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElMensajeDeTransferencia;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.Navegar;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.userinterfaces.MenuCuenta;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pregunta 2: apertura de cuentas y transferencia de fondos.
 */
public class CuentasStepDefinitions {

    @Dado("que {actor} es un cliente registrado en ParaBank")
    public void esClienteRegistrado(Actor actor) {
        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(DatosDePrueba.clienteNuevo()),
                WaitUntil.the(tituloDeBienvenida(), isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    @Cuando("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(AbrirNuevaCuenta.deTipo(tipo));
    }

    @Cuando("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiere(String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Navegar.a(MenuCuenta.RESUMEN_CUENTAS, PaginaResumenCuentas.filaDe(nuevaCuenta)),
                WaitUntil.the(PaginaResumenCuentas.saldoDe(nuevaCuenta), isVisible())
                        .forNoMoreThan(Duration.ofSeconds(20))
        );

        String saldoInicial = Text.of(PaginaResumenCuentas.saldoDe(nuevaCuenta)).answeredBy(actor);
        actor.remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);

        actor.attemptsTo(TransferirFondos.de(cuentaPrincipal, nuevaCuenta, monto));
    }

    @Entonces("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        String esperado = Dinero.formatear(monto) + " has been transferred from account #"
                + cuentaPrincipal + " to account #" + nuevaCuenta + ".";

        actor.attemptsTo(
                WaitUntil.the(mensajeDeTransferencia(esperado), isVisible())
                        .forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(ElMensajeDeTransferencia.actual()).contains(esperado)
        );
    }

    @Entonces("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentar(String incremento) {
        Actor actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        String saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);
        String esperado = Dinero.sumar(saldoInicial, incremento);

        actor.attemptsTo(
                Navegar.a(MenuCuenta.RESUMEN_CUENTAS, PaginaResumenCuentas.filaDe(nuevaCuenta)),
                WaitUntil.the(PaginaResumenCuentas.saldoDe(nuevaCuenta), isVisible())
                        .forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(ElSaldoDeLaCuenta.de(nuevaCuenta)).isEqualTo(esperado)
        );
    }

    private static Target tituloDeBienvenida() {
        return Target.the("título de bienvenida")
                .locatedBy("//div[@id='rightPanel']//h1[contains(normalize-space(.), 'Welcome ')]");
    }

    private static Target mensajeDeTransferencia(String esperado) {
        return Target.the("mensaje de transferencia")
                .locatedBy("//div[@id='showResult']//p[contains(normalize-space(.), '"
                        + esperado + "')]");
    }
}
