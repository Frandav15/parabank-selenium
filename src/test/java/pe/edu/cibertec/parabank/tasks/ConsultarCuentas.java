package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.*;

public class ConsultarCuentas {

    public static Performable enElResumen() {
        return Task.where("{0} consulta el resumen de cuentas",

                Click.on(ENLACE_RESUMEN),

                WaitUntil.the(CUENTA_PRINCIPAL, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private ConsultarCuentas() {
    }
}