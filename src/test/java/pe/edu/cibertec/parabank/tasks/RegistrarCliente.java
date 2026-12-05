package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.APELLIDO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.BOTON_REGISTRAR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CIUDAD;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CLAVE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CODIGO_POSTAL;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.CONFIRMACION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.DIRECCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ESTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.NOMBRE;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.SSN;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TELEFONO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.USUARIO;

/**
 * Completa y envía el formulario de registro de ParaBank.
 * Si el cliente no trae usuario, se genera uno dinámicamente y se recuerda
 * en la memoria del actor para poder verificar el título "Welcome <usuario>".
 */
public class RegistrarCliente {

    private static final Logger LOG = LoggerFactory.getLogger(RegistrarCliente.class);

    public static Performable conLosDatos(Cliente cliente) {
        return Task.where("{0} registra un cliente con los datos del formulario", actor -> {
            Cliente datos = cliente.usuario().isBlank()
                    ? cliente.conUsuario(DatosDePrueba.usuarioAleatorio())
                    : cliente;

            actor.remember(ClavesMemoria.USUARIO, datos.usuario());
            LOG.info("Usuario generado para la ejecución: {}", datos.usuario());
            System.out.println(">> Usuario generado para la ejecución: " + datos.usuario());

            actor.attemptsTo(
                    EscribirSiHayValor.en(NOMBRE, datos.nombre()),
                    EscribirSiHayValor.en(APELLIDO, datos.apellido()),
                    EscribirSiHayValor.en(DIRECCION, datos.direccion()),
                    EscribirSiHayValor.en(CIUDAD, datos.ciudad()),
                    EscribirSiHayValor.en(ESTADO, datos.estado()),
                    EscribirSiHayValor.en(CODIGO_POSTAL, datos.codigoPostal()),
                    EscribirSiHayValor.en(TELEFONO, datos.telefono()),
                    EscribirSiHayValor.en(SSN, datos.ssn()),
                    EscribirSiHayValor.en(USUARIO, datos.usuario()),
                    EscribirSiHayValor.en(CLAVE, datos.clave()),
                    EscribirSiHayValor.en(CONFIRMACION, datos.confirmacion()),
                    Click.on(BOTON_REGISTRAR)
            );
        });
    }

    private RegistrarCliente() {
    }
}
