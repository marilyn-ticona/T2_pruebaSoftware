package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElMensajeVisibleEnElPanel;
import pe.edu.cibertec.parabank.questions.LosMensajesDeError;
import pe.edu.cibertec.parabank.questions.LosTitulosVisibles;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pasos de verificación reutilizables por registro, cuentas y pagos.
 */
public class MensajesStepDefinitions {

    @Entonces("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(queContiene(mensaje), isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(ElMensajeVisibleEnElPanel.actual()).contains(mensaje)
        );
    }

    @Entonces("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(conTextoExacto(titulo), isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(LosTitulosVisibles.actual()).contains(titulo)
        );
    }

    @Entonces("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(errorConTextoExacto(mensaje), isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(LosMensajesDeError.actual()).contains(mensaje)
        );
    }

    private static Target queContiene(String texto) {
        return Target.the("elemento que contiene '" + texto + "'")
                .locatedBy("//div[@id='rightPanel']//*[self::h1 or self::p]"
                        + "[contains(normalize-space(.), '" + texto + "')]");
    }

    private static Target conTextoExacto(String texto) {
        return Target.the("título '" + texto + "'")
                .locatedBy("//div[@id='rightPanel']//*[self::h1 or self::h2]"
                        + "[normalize-space(.)='" + texto + "']");
    }

    private static Target errorConTextoExacto(String texto) {
        return Target.the("error '" + texto + "'")
                .locatedBy("//div[@id='rightPanel']//span[contains(@class,'error')]"
                        + "[normalize-space(.)='" + texto + "']");
    }
}
