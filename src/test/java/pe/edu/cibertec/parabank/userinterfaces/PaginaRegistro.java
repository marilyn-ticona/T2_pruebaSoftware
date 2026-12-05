package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Localizadores del formulario de registro de ParaBank.
 * Se usan los atributos name, que son estables, porque algunos id pueden cambiar.
 */
public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo First Name")
            .locatedBy("css:input[name='customer.firstName']");
    public static final Target APELLIDO = Target.the("campo Last Name")
            .locatedBy("css:input[name='customer.lastName']");
    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("css:input[name='customer.address.street']");
    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("css:input[name='customer.address.city']");
    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("css:input[name='customer.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("css:input[name='customer.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo Phone #")
            .locatedBy("css:input[name='customer.phoneNumber']");
    public static final Target SSN = Target.the("campo SSN")
            .locatedBy("css:input[name='customer.ssn']");
    public static final Target USUARIO = Target.the("campo Username")
            .locatedBy("css:input[name='customer.username']");
    public static final Target CLAVE = Target.the("campo Password")
            .locatedBy("css:input[name='customer.password']");
    public static final Target CONFIRMACION = Target.the("campo Confirm")
            .locatedBy("css:input[name='repeatedPassword']");
    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("css:input[type='submit'][value='Register']");

    public static final Target TITULO = Target.the("título de la página de registro")
            .locatedBy("#rightPanel h1.title");
    public static final Target MENSAJE_EXITO = Target.the("mensaje de cuenta creada")
            .locatedBy("#rightPanel p");
    public static final Target MENSAJES_DE_ERROR = Target.the("mensajes de error del formulario")
            .locatedBy("#rightPanel span.error");

    private PaginaRegistro() {
    }
}
