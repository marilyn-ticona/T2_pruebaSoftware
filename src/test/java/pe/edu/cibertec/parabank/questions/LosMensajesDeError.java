package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * Texto de los mensajes de error visibles del panel derecho.
 */
public class LosMensajesDeError implements Question<String> {

    private static final Target ERRORES = Target.the("mensajes de error del panel derecho")
            .locatedBy("//div[@id='rightPanel']//span[contains(@class,'error')]");

    public static Question<String> actual() {
        return new LosMensajesDeError();
    }

    @Override
    public String answeredBy(Actor actor) {
        Collection<String> errores = Text.ofEach(ERRORES).answeredBy(actor);
        return errores.stream()
                .filter(error -> error != null && !error.isBlank())
                .map(error -> error.replaceAll("\\s+", " ").trim())
                .collect(Collectors.joining(" | "));
    }
}
