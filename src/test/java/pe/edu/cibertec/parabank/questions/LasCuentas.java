package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;

import java.math.BigDecimal;

public class LasCuentas {

    public static Question<String> cuentaPrincipal() {
        return Question.about("numero de la cuenta principal")
                .answeredBy(actor ->
                        PaginaResumenCuentas.CUENTA_PRINCIPAL
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<String> nuevaCuenta() {
        return Question.about("numero de la nueva cuenta")
                .answeredBy(actor ->
                        PaginaAperturaCuenta.NUMERO_NUEVA_CUENTA
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<String> tituloApertura() {
        return Question.about("titulo de apertura de cuenta")
                .answeredBy(actor ->
                        PaginaAperturaCuenta.TITULO_CONFIRMACION
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<BigDecimal> saldoDe(String numeroCuenta) {
        return Question.about("saldo de la cuenta " + numeroCuenta)
                .answeredBy(actor -> {

                    String saldo = PaginaResumenCuentas.SALDO_CUENTA
                            .of(numeroCuenta)
                            .resolveFor(actor)
                            .waitUntilVisible()
                            .getText();

                    return new BigDecimal(
                            saldo.replace("$", "")
                                    .replace(",", "")
                                    .trim()
                    );
                });
    }

    private LasCuentas() {
    }
}