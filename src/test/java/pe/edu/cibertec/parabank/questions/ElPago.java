package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios;

public class ElPago {

    public static Question<String> titulo() {
        return Question.about("titulo del pago")
                .answeredBy(actor ->
                        PaginaPagoServicios.TITULO_CONFIRMACION
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<String> mensaje() {
        return Question.about("mensaje de confirmacion del pago")
                .answeredBy(actor ->
                        PaginaPagoServicios.MENSAJE_CONFIRMACION
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<String> error() {
        return Question.about("mensaje de error del pago")
                .answeredBy(actor ->
                        PaginaPagoServicios.ERROR_CUENTAS
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    private ElPago() {
    }
}