package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 0)
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Before(order = 1)
    public void registrarInicio(Scenario escenario) {
        LOG.info(">> Iniciando: {} {}", escenario.getName(), escenario.getSourceTagNames());
    }

    @After(order = 1)
    public void registrarResultado(Scenario escenario) {
        LOG.info("<< Resultado: {} -> {}", escenario.getName(), escenario.getStatus());
    }

    @After(order = 0)
    public void cerrarEscenario() {
        OnStage.drawTheCurtain();
    }
}
