package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensajeDelPago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pregunta 3: pago de servicios (Bill Pay).
 */
public class PagosStepDefinitions {

    @Cuando("paga {string} al beneficiario con los siguientes datos:")
    public void pagaAlBeneficiario(String monto, Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.a(beneficiario, monto, beneficiario.cuenta()));
    }

    @Cuando("intenta pagar {string} al beneficiario con los siguientes datos:")
    public void intentaPagarAlBeneficiario(String monto, Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.a(beneficiario, monto, "000000000"));
    }

    @Entonces("debería ver que el pago a {string} por {string} fue exitoso")
    public void deberiaVerQueElPagoFueExitoso(String nombreBeneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String esperado = "Bill Payment to " + nombreBeneficiario + " in the amount of "
                + Dinero.formatear(monto) + " from account " + cuentaPrincipal + " was successful.";

        actor.attemptsTo(
                WaitUntil.the(mensajeDelPago(esperado), isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(ElMensajeDelPago.actual()).contains(esperado)
        );
    }

    private static Target mensajeDelPago(String esperado) {
        return Target.the("mensaje del pago")
                .locatedBy("//div[@id='billpayResult']//p[contains(normalize-space(.), '"
                        + esperado + "')]");
    }
}
