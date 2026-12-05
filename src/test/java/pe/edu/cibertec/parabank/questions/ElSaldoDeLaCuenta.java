package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;

/**
 * Saldo (en formato "$0.00") de una cuenta del resumen de cuentas.
 */
public class ElSaldoDeLaCuenta implements Question<String> {

    private final String numeroCuenta;

    private ElSaldoDeLaCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static Question<String> de(String numeroCuenta) {
        return new ElSaldoDeLaCuenta(numeroCuenta);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PaginaResumenCuentas.saldoDe(numeroCuenta)).answeredBy(actor).trim();
    }
}
