package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores del resumen de cuentas (Accounts Overview).
 * La tabla se llena por AJAX; por eso se espera a que exista la fila.
 */
public class PaginaResumenCuentas {

    public static final Target TABLA = Target.the("tabla de cuentas")
            .locatedBy("#accountTable");
    public static final Target FILAS = Target.the("filas de cuentas")
            .locatedBy("#accountTable tbody tr");

    public static Target filaDe(String numeroCuenta) {
        return Target.the("fila de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='{0}']]")
                .of(numeroCuenta);
    }

    public static Target saldoDe(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//tr[td[1]/a[normalize-space()='{0}']]/td[2]")
                .of(numeroCuenta);
    }

    private PaginaResumenCuentas() {
    }
}
