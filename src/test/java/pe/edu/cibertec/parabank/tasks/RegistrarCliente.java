package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente {

    public static Performable conDatos(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro",

                WaitUntil.the(NOMBRE, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                EscribirSiHayValor.en(NOMBRE, cliente.nombre()),
                EscribirSiHayValor.en(APELLIDO, cliente.apellido()),
                EscribirSiHayValor.en(DIRECCION, cliente.direccion()),
                EscribirSiHayValor.en(CIUDAD, cliente.ciudad()),
                EscribirSiHayValor.en(ESTADO, cliente.estado()),
                EscribirSiHayValor.en(CODIGO_POSTAL, cliente.codigoPostal()),
                EscribirSiHayValor.en(TELEFONO, cliente.telefono()),
                EscribirSiHayValor.en(SSN, cliente.ssn()),
                EscribirSiHayValor.en(USUARIO, cliente.usuario()),
                EscribirSiHayValor.en(CLAVE, cliente.clave()),
                EscribirSiHayValor.en(CONFIRMACION, cliente.confirmacion()),

                Click.on(BOTON_REGISTRAR)
        );
    }

    private RegistrarCliente() {
    }
}