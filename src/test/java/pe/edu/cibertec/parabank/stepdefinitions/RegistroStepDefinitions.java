package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.targets.Target;

import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.questions.ElRegistro;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistroStepDefinitions {

    @Given("que {actor} ingresa a la pagina de registro")
    public void ingresarAlRegistro(Actor actor) {

        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal()
        );
    }

    @When("completa el formulario de registro con los datos")
    public void completarFormulario(Cliente cliente) {

        Actor actor = OnStage.theActorInTheSpotlight();

        actor.remember("usuarioRegistro", cliente.usuario());

        actor.attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @Then("deberia ver el titulo de bienvenida con su usuario")
    public void verificarTituloBienvenida() {

        Actor actor = OnStage.theActorInTheSpotlight();

        String usuario = actor.recall("usuarioRegistro");

        actor.attemptsTo(
                Ensure.that(ElRegistro.tituloBienvenida())
                        .isEqualTo("Welcome " + usuario)
        );
    }

    @Then("deberia ver el mensaje {string}")
    public void verificarMensaje(String mensaje) {

        Actor actor = OnStage.theActorInTheSpotlight();

        actor.attemptsTo(
                Ensure.that(ElRegistro.mensajeBienvenida())
                        .isEqualTo(mensaje)
        );
    }

    @Then("deberia ver el error {string}")
    public void verificarError(String mensaje) {

        Actor actor = OnStage.theActorInTheSpotlight();

        Target campo = switch (mensaje) {
            case "First name is required." -> ERROR_NOMBRE;
            case "Social Security Number is required." -> ERROR_SSN;
            case "Passwords did not match." -> ERROR_CONFIRMACION;

            default -> throw new IllegalArgumentException(
                    "Mensaje de error no reconocido: " + mensaje
            );
        };

        actor.attemptsTo(
                Ensure.that(ElRegistro.mensajeError(campo))
                        .isEqualTo(mensaje)
        );
    }
}