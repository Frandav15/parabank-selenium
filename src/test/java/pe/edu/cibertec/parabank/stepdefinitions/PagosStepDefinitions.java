package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;

import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.questions.ElPago;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PagosStepDefinitions {

    @When("realiza un pago con los datos del beneficiario")
    public void realizarPago(Beneficiario beneficiario) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String cuentaPrincipal =
                actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                PagarServicio.conDatos(
                        beneficiario,
                        cuentaPrincipal
                )
        );
    }

    @Then("debería ver el titulo de pago {string}")
    public void verificarTitulo(String titulo) {

        Actor actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                Ensure.that(ElPago.titulo())
                        .isEqualTo(titulo)
        );
    }

    @Then("debería ver la confirmacion del pago a {string} por {string}")
    public void verificarConfirmacion(
            String beneficiario,
            String monto) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String cuentaPrincipal =
                actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String montoFormateado = new BigDecimal(monto)
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString();

        String mensajeEsperado =
                "Bill Payment to " + beneficiario
                        + " in the amount of $" + montoFormateado
                        + " from account " + cuentaPrincipal
                        + " was successful.";

        System.out.println("Beneficiario: " + beneficiario);
        System.out.println("Monto: $" + montoFormateado);
        System.out.println("Cuenta principal: " + cuentaPrincipal);
        System.out.println("Mensaje esperado: " + mensajeEsperado);

        actor.attemptsTo(
                Ensure.that(ElPago.mensaje())
                        .isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el error de pago {string}")
    public void verificarError(String mensaje) {

        Actor actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                Ensure.that(ElPago.error())
                        .isEqualTo(mensaje)
        );
    }
}
