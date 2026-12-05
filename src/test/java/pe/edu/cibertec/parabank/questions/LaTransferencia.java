package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;

public class LaTransferencia {

    public static Question<String> titulo() {
        return Question.about("titulo de la transferencia")
                .answeredBy(actor ->
                        PaginaTransferencia.TITULO_CONFIRMACION
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    public static Question<String> mensaje() {
        return Question.about("mensaje de la transferencia")
                .answeredBy(actor ->
                        PaginaTransferencia.MENSAJE_TRANSFERENCIA
                                .resolveFor(actor)
                                .waitUntilVisible()
                                .getText().trim()
                );
    }

    private LaTransferencia() {
    }
}