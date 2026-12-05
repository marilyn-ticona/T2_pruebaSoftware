package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores de la opción Transfer Funds de ParaBank.
 */
public class PaginaTransferencia {

    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("#amount");
    public static final Target CUENTA_ORIGEN = Target.the("selector de cuenta de origen")
            .locatedBy("#fromAccountId");
    public static final Target CUENTA_DESTINO = Target.the("selector de cuenta de destino")
            .locatedBy("#toAccountId");
    public static final Target OPCIONES_CUENTA_ORIGEN = Target.the("opciones de cuenta de origen")
            .locatedBy("#fromAccountId option");
    public static final Target OPCIONES_CUENTA_DESTINO = Target.the("opciones de cuenta de destino")
            .locatedBy("#toAccountId option");
    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("#transferForm input[type='submit']");

    public static final Target TITULO_RESULTADO = Target.the("título Transfer Complete!")
            .locatedBy("#showResult h1.title");
    public static final Target MENSAJE_RESULTADO = Target.the("mensaje de la transferencia")
            .locatedBy("#showResult p");

    private PaginaTransferencia() {
    }
}
