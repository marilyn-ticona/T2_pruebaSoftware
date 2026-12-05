package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Menú lateral de opciones disponible cuando el cliente ya inició sesión.
 */
public class MenuCuenta {

    public static final Target ABRIR_CUENTA = Target.the("enlace Open New Account")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Open New Account']");
    public static final Target RESUMEN_CUENTAS = Target.the("enlace Accounts Overview")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Accounts Overview']");
    public static final Target TRANSFERENCIAS = Target.the("enlace Transfer Funds")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Transfer Funds']");
    public static final Target PAGOS = Target.the("enlace Bill Pay")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Bill Pay']");

    private MenuCuenta() {
    }
}
