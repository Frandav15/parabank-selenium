package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class ElRegistro {

    public static Question<String> tituloBienvenida() {
        return Question.about("el titulo de bienvenida")
                .answeredBy(actor -> TITULO_BIENVENIDA
                        .resolveFor(actor)
                        .waitUntilVisible()
                        .getText());
    }

    public static Question<String> mensajeBienvenida() {
        return Question.about("el mensaje de registro exitoso")
                .answeredBy(actor -> MENSAJE_BIENVENIDA
                        .resolveFor(actor)
                        .waitUntilVisible()
                        .getText());
    }

    public static Question<String> mensajeError(Target campo) {
        return Question.about("el mensaje de error del formulario")
                .answeredBy(actor -> campo
                        .resolveFor(actor)
                        .waitUntilVisible()
                        .getText());
    }

    private ElRegistro() {
    }
}