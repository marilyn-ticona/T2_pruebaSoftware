package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElTituloDeBienvenida;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Pregunta 1: registro de clientes.
 */
public class RegistroStepDefinitions {

    @Cuando("registra un cliente con los siguientes datos:")
    public void registraUnClienteConLosSiguientesDatos(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(cliente));
    }

    @Entonces("debería ver el título de bienvenida del usuario registrado")
    public void deberiaVerElTituloDeBienvenida() {
        String usuario = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        String esperado = "Welcome " + usuario;

        Target titulo = Target.the("título de bienvenida")
                .locatedBy("//div[@id='rightPanel']//h1[contains(normalize-space(.), '"
                        + esperado + "')]");

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(titulo, isVisible()).forNoMoreThan(Duration.ofSeconds(20)),
                Ensure.that(ElTituloDeBienvenida.actual()).isEqualTo(esperado)
        );
    }
}
