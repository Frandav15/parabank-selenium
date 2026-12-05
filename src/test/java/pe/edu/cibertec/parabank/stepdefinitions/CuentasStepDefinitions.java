package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;

import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.questions.*;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.math.BigDecimal;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void clienteRegistrado(Actor actor) {

        String usuario = DatosDePrueba.usuarioAleatorio();

        Cliente cliente = new Cliente(
                "Ana",
                "Garcia",
                "Av. Espana 123",
                "Trujillo",
                "La Libertad",
                "13001",
                "987654321",
                "123456789",
                usuario,
                "Banco2026",
                "Banco2026"
        );

        actor.remember(ClavesMemoria.USUARIO, usuario);

        System.out.println("Usuario generado: " + usuario);

        actor.attemptsTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conDatos(cliente),
                ConsultarCuentas.enElResumen()
        );

        String cuentaPrincipal =
                actor.asksFor(LasCuentas.cuentaPrincipal());

        actor.remember(
                ClavesMemoria.CUENTA_PRINCIPAL,
                cuentaPrincipal
        );

        System.out.println("Cuenta principal: " + cuentaPrincipal);
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abrirNuevaCuenta(String tipo) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String cuentaPrincipal =
                actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        actor.attemptsTo(
                AbrirCuenta.deTipo(tipo, cuentaPrincipal)
        );

        String nuevaCuenta =
                actor.asksFor(LasCuentas.nuevaCuenta());

        actor.remember(
                ClavesMemoria.NUEVA_CUENTA,
                nuevaCuenta
        );

        System.out.println("Nueva cuenta: " + nuevaCuenta);
    }

    @Then("debería ver el mensaje {string}")
    public void verificarMensaje(String mensaje) {

        Actor actor = OnStage.theActorInTheSpotlight();

        switch (mensaje) {

            case "Account Opened!" -> actor.attemptsTo(
                    Ensure.that(LasCuentas.tituloApertura())
                            .isEqualTo(mensaje)
            );

            case "Transfer Complete!" -> actor.attemptsTo(
                    Ensure.that(LaTransferencia.titulo())
                            .isEqualTo(mensaje)
            );

            default -> throw new IllegalArgumentException(
                    "Mensaje no reconocido: " + mensaje
            );
        }
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transferirFondos(String monto) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String origen =
                actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String destino =
                actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                ConsultarCuentas.enElResumen()
        );

        BigDecimal saldoInicial =
                actor.asksFor(LasCuentas.saldoDe(destino));

        actor.remember(
                ClavesMemoria.SALDO_INICIAL,
                saldoInicial
        );

        System.out.println("Saldo inicial: " + saldoInicial);

        actor.attemptsTo(
                TransferirFondos.entreCuentas(
                        monto,
                        origen,
                        destino
                )
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void verificarTransferencia(String monto) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String origen =
                actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

        String destino =
                actor.recall(ClavesMemoria.NUEVA_CUENTA);

        String mensajeEsperado =
                monto + " has been transferred from account #"
                        + origen + " to account #" + destino + ".";

        actor.attemptsTo(
                Ensure.that(LaTransferencia.mensaje())
                        .isEqualTo(mensajeEsperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void verificarSaldoFinal(String monto) {

        Actor actor = OnStage.theActorInTheSpotlight();

        String nuevaCuenta =
                actor.recall(ClavesMemoria.NUEVA_CUENTA);

        BigDecimal saldoInicial =
                actor.recall(ClavesMemoria.SALDO_INICIAL);

        BigDecimal montoTransferido = new BigDecimal(
                monto.replace("$", "")
                        .replace(",", "")
                        .trim()
        );

        BigDecimal saldoEsperado =
                saldoInicial.add(montoTransferido);

        actor.attemptsTo(
                ConsultarCuentas.enElResumen()
        );

        BigDecimal saldoFinal =
                actor.asksFor(LasCuentas.saldoDe(nuevaCuenta));

        System.out.println("Saldo inicial: " + saldoInicial);
        System.out.println("Monto transferido: " + montoTransferido);
        System.out.println("Saldo esperado: " + saldoEsperado);
        System.out.println("Saldo final: " + saldoFinal);

        actor.attemptsTo(
                Ensure.that(saldoFinal.compareTo(saldoEsperado))
                        .isEqualTo(0)
        );
    }
}