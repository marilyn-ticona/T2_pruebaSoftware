package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * Devuelve el texto de los títulos y párrafos del panel derecho.
 * Sirve para verificar mensajes cuyo contenedor exacto puede variar.
 */
public class ElMensajeVisibleEnElPanel implements Question<String> {

    private static final Target TEXTOS_DEL_PANEL = Target.the("textos del panel derecho")
            .locatedBy("//div[@id='rightPanel']//*[self::h1 or self::p]");

    public static Question<String> actual() {
        return new ElMensajeVisibleEnElPanel();
    }

    @Override
    public String answeredBy(Actor actor) {
        Collection<String> textos = Text.ofEach(TEXTOS_DEL_PANEL).answeredBy(actor);
        return textos.stream()
                .filter(texto -> texto != null && !texto.isBlank())
                .map(texto -> texto.replaceAll("\\s+", " ").trim())
                .collect(Collectors.joining(" | "));
    }
}
