package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.interactions.EscribirSiHayValor;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.*;

public class PagarServicio {

    public static Performable conDatos(
            Beneficiario beneficiario,
            String cuentaPrincipal) {

        Target opcionCuenta = Target
                .the("Cuenta principal disponible")
                .locatedBy("//select[@name='fromAccountId']/option[@value='{0}']")
                .of(cuentaPrincipal);

        return Task.where(
                "{0} realiza un pago a " + beneficiario.nombre(),

                Click.on(ENLACE_PAGOS),

                WaitUntil.the(NOMBRE, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                WaitUntil.the(opcionCuenta, isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                EscribirSiHayValor.en(NOMBRE, beneficiario.nombre()),

                EscribirSiHayValor.en(DIRECCION, beneficiario.direccion()),

                EscribirSiHayValor.en(CIUDAD, beneficiario.ciudad()),

                EscribirSiHayValor.en(ESTADO, beneficiario.estado()),

                EscribirSiHayValor.en(CODIGO_POSTAL, beneficiario.codigoPostal()),

                EscribirSiHayValor.en(TELEFONO, beneficiario.telefono()),

                EscribirSiHayValor.en(CUENTA, beneficiario.cuenta()),

                EscribirSiHayValor.en(VERIFICAR_CUENTA, beneficiario.verificarCuenta()),

                EscribirSiHayValor.en(MONTO, beneficiario.monto()),

                SelectFromOptions.byValue(cuentaPrincipal)
                        .from(CUENTA_ORIGEN),

                Click.on(BOTON_PAGAR)
        );
    }

    private PagarServicio() {
    }
}