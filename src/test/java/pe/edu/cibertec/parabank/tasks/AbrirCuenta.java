package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.*;

public class AbrirCuenta {

    public static Performable deTipo(String tipo, String cuentaPrincipal) {

        Target opcionCuenta = Target
                .the("Cuenta principal disponible")
                .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']")
                .of(cuentaPrincipal);

        return Task.where("{0} abre una cuenta de tipo " + tipo,

                Click.on(ENLACE_ABRIR_CUENTA),

                WaitUntil.the(TIPO_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                WaitUntil.the(opcionCuenta, isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                SelectFromOptions.byVisibleText(tipo)
                        .from(TIPO_CUENTA),

                SelectFromOptions.byValue(cuentaPrincipal)
                        .from(CUENTA_ORIGEN),

                Click.on(BOTON_ABRIR_CUENTA),

                WaitUntil.the(NUMERO_NUEVA_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(30))
        );
    }

    private AbrirCuenta() {
    }
}