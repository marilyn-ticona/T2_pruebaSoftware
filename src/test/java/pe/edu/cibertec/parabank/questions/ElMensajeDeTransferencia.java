package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.MENSAJE_RESULTADO;

/**
 * Mensaje de confirmación de una transferencia:
 * "$50.00 has been transferred from account #123 a account #456."
 */
public class ElMensajeDeTransferencia implements Question<String> {

    public static Question<String> actual() {
        return new ElMensajeDeTransferencia();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(MENSAJE_RESULTADO).answeredBy(actor).replaceAll("\\s+", " ").trim();
    }
}
