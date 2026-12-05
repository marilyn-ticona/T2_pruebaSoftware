package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

public class ElTitulo {

    public static Question<String> deLaPagina() {
        return Question.about("el título de la página")
                .answeredBy(actor -> TITULO.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElTitulo() {
    }
}
