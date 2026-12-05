package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.ParameterType;
import io.cucumber.java.DataTableType;
import io.cucumber.datatable.DataTable;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }



    @DataTableType
    public Cliente cliente(DataTable tabla) {

        Map<String, String> datos = new HashMap<>();

        for (List<String> fila : tabla.cells()) {
            datos.put(
                    fila.get(0),
                    fila.get(1) == null ? "" : fila.get(1)
            );
        }

        String usuario = DatosDePrueba.usuarioAleatorio();

        System.out.println("Usuario generado: " + usuario);

        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                usuario,
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }


    @DataTableType
    public Beneficiario beneficiario(DataTable tabla) {

        Map<String, String> datos = new HashMap<>();

        for (List<String> fila : tabla.cells()) {
            datos.put(
                    fila.get(0),
                    fila.get(1) == null ? "" : fila.get(1)
            );
        }

        return new Beneficiario(
                datos.get("nombre"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("cuenta"),
                datos.get("verificarCuenta"),
                datos.get("monto")
        );
    }
}