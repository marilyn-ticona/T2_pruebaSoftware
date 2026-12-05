package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores de la opción Open New Account de ParaBank.
 */
public class PaginaAperturaCuenta {

    public static final Target TIPO_CUENTA = Target.the("selector de tipo de cuenta")
            .locatedBy("#type");
    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta de origen")
            .locatedBy("#fromAccountId");
    public static final Target OPCIONES_CUENTA_ORIGEN = Target.the("opciones de cuenta de origen")
            .locatedBy("#fromAccountId option");
    public static final Target BOTON_ABRIR = Target.the("botón Open New Account")
            .locatedBy("css:input[value='Open New Account']");

    public static final Target TITULO_RESULTADO = Target.the("título Account Opened!")
            .locatedBy("#openAccountResult h1.title");
    public static final Target NUMERO_NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("#newAccountId");

    private PaginaAperturaCuenta() {
    }
}
