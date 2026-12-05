package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.questions.SelectedValue;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static pe.edu.cibertec.parabank.userinterfaces.MenuCuenta.PAGOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.BOTON_ENVIAR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CIUDAD;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CODIGO_POSTAL;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.CUENTA_ORIGEN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.DIRECCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ESTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MONTO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.NOMBRE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.TELEFONO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.VERIFICACION;

/**
 * Registra un pago de servicio (Bill Pay) a un beneficiario.
 * El número de verificación se recibe por separado para poder probar el caso
 * en que las cuentas no coinciden.
 */
public class PagarServicio {

    public static Performable a(Beneficiario beneficiario, String monto, String cuentaVerificacion) {
        return Task.where("{0} paga $" + monto + " a " + beneficiario.nombre() + " desde su cuenta",
                actor -> {
                    actor.attemptsTo(Navegar.a(PAGOS, NOMBRE));

                    String cuentaPrincipal = SelectedValue.of(CUENTA_ORIGEN).answeredBy(actor);
                    actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);

                    actor.attemptsTo(
                            Enter.theValue(beneficiario.nombre()).into(NOMBRE),
                            Enter.theValue(beneficiario.direccion()).into(DIRECCION),
                            Enter.theValue(beneficiario.ciudad()).into(CIUDAD),
                            Enter.theValue(beneficiario.estado()).into(ESTADO),
                            Enter.theValue(beneficiario.codigoPostal()).into(CODIGO_POSTAL),
                            Enter.theValue(beneficiario.telefono()).into(TELEFONO),
                            Enter.theValue(beneficiario.cuenta()).into(CUENTA),
                            Enter.theValue(cuentaVerificacion).into(VERIFICACION),
                            Enter.theValue(monto).into(MONTO),
                            SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_ORIGEN),
                            Click.on(BOTON_ENVIAR)
                    );
                });
    }

    private PagarServicio() {
    }
}
