package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

/**
 * Título de bienvenida que muestra ParaBank después de registrar al cliente.
 */
public class ElTituloDeBienvenida implements Question<String> {

    public static Question<String> actual() {
        return new ElTituloDeBienvenida();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(TITULO).answeredBy(actor).replaceAll("\\s+", " ").trim();
    }
}
