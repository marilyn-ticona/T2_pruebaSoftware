package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * Texto de los títulos visibles del panel derecho.
 */
public class LosTitulosVisibles implements Question<String> {

    private static final Target TITULOS = Target.the("títulos del panel derecho")
            .locatedBy("//div[@id='rightPanel']//*[self::h1 or self::h2]");

    public static Question<String> actual() {
        return new LosTitulosVisibles();
    }

    @Override
    public String answeredBy(Actor actor) {
        Collection<String> titulos = Text.ofEach(TITULOS).answeredBy(actor);
        return titulos.stream()
                .filter(titulo -> titulo != null && !titulo.isBlank())
                .map(titulo -> titulo.replaceAll("\\s+", " ").trim())
                .collect(Collectors.joining(" | "));
    }
}
