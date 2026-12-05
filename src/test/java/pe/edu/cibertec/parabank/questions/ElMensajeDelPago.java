package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MENSAJE_RESULTADO;

/**
 * Mensaje de confirmación de un pago de servicio.
 */
public class ElMensajeDelPago implements Question<String> {

    public static Question<String> actual() {
        return new ElMensajeDelPago();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(MENSAJE_RESULTADO).answeredBy(actor).replaceAll("\\s+", " ").trim();
    }
}
