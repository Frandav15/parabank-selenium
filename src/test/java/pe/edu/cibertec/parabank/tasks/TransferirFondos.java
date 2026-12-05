package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class TransferirFondos {

    public static Performable entreCuentas(
            String monto,
            String origen,
            String destino) {

        Target opcionOrigen = Target
                .the("Cuenta de origen disponible")
                .locatedBy("//select[@id='fromAccountId']/option[@value='{0}']")
                .of(origen);

        Target opcionDestino = Target
                .the("Cuenta de destino disponible")
                .locatedBy("//select[@id='toAccountId']/option[@value='{0}']")
                .of(destino);

        return Task.where("{0} transfiere " + monto + " dolares",

                Click.on(ENLACE_TRANSFERENCIA),

                WaitUntil.the(MONTO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                WaitUntil.the(opcionOrigen, isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                WaitUntil.the(opcionDestino, isPresent())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                Enter.theValue(monto).into(MONTO),

                SelectFromOptions.byValue(origen)
                        .from(CUENTA_ORIGEN),

                SelectFromOptions.byValue(destino)
                        .from(CUENTA_DESTINO),

                Click.on(BOTON_TRANSFERIR),

                WaitUntil.the(TITULO_CONFIRMACION, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private TransferirFondos() {
    }
}