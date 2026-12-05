package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores de Bill Pay.
 * El campo teléfono genera un id dinámico (por ejemplo
 * "c31dd5b9-8a58-44ea-8f2b-21250c471f75"), por eso se usa el atributo name,
 * que es estable. Lo mismo aplica al resto de campos del formulario.
 */
public class PaginaPagos {

    public static final Target NOMBRE = Target.the("campo Payee Name")
            .locatedBy("css:input[name='payee.name']");
    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("css:input[name='payee.address.street']");
    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("css:input[name='payee.address.city']");
    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("css:input[name='payee.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("css:input[name='payee.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo Phone Number")
            .locatedBy("css:input[name='payee.phoneNumber']");
    public static final Target CUENTA = Target.the("campo Account #")
            .locatedBy("css:input[name='payee.accountNumber']");
    public static final Target VERIFICACION = Target.the("campo Verify Account")
            .locatedBy("css:input[name='verifyAccount']");
    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("css:input[name='amount']");
    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta de origen")
            .locatedBy("css:select[name='fromAccountId']");
    public static final Target BOTON_ENVIAR = Target.the("botón Send Payment")
            .locatedBy("css:input[value='Send Payment']");

    public static final Target TITULO_RESULTADO = Target.the("título Bill Payment Complete")
            .locatedBy("#billpayResult h1.title");
    public static final Target MENSAJE_RESULTADO = Target.the("mensaje del pago")
            .locatedBy("#billpayResult p");
    public static final Target ERROR_CUENTAS_NO_COINCIDEN = Target.the("error de cuentas que no coinciden")
            .locatedBy("#validationModel-verifyAccount-mismatch");

    private PaginaPagos() {
    }
}
