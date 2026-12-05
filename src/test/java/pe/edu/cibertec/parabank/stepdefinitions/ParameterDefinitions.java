package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    /**
     * Convierte la tabla vertical del formulario de registro en un Cliente.
     * Ejemplo:
     *   | campo    | valor      |
     *   | nombre   | Ana        |
     *   | apellido | Ticona     |
     */
    @DataTableType
    public Cliente cliente(DataTable tabla) {
        Map<String, String> datos = aMapa(tabla);
        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                datos.get("usuario"),
                datos.get("clave"),
                datos.get("confirmacion"));
    }

    /**
     * Convierte la tabla vertical del beneficiario de Bill Pay en un Beneficiario.
     */
    @DataTableType
    public Beneficiario beneficiario(DataTable tabla) {
        Map<String, String> datos = aMapa(tabla);
        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"));
    }

    /**
     * Dentro de un @DataTableType no se puede usar tabla.asMap(), por eso se leen
     * las celdas crudas y se arma el mapa de "campo" -> "valor".
     */
    private static Map<String, String> aMapa(DataTable tabla) {
        Map<String, String> datos = new LinkedHashMap<>();
        for (List<String> fila : tabla.cells()) {
            if (fila.size() >= 2) {
                String clave = fila.get(0) == null ? "" : fila.get(0).trim();
                String valor = fila.get(1) == null ? "" : fila.get(1).trim();
                datos.put(clave, valor);
            }
        }
        return datos;
    }
}
