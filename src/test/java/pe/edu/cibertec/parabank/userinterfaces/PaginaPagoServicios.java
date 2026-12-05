package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPagoServicios {

    public static final Target ENLACE_PAGOS = Target
            .the("Enlace Bill Pay")
            .located(By.linkText("Bill Pay"));

    public static final Target NOMBRE = Target
            .the("Nombre del beneficiario")
            .located(By.name("payee.name"));

    public static final Target DIRECCION = Target
            .the("Direccion del beneficiario")
            .located(By.name("payee.address.street"));

    public static final Target CIUDAD = Target
            .the("Ciudad del beneficiario")
            .located(By.name("payee.address.city"));

    public static final Target ESTADO = Target
            .the("Estado del beneficiario")
            .located(By.name("payee.address.state"));

    public static final Target CODIGO_POSTAL = Target
            .the("Codigo postal")
            .located(By.name("payee.address.zipCode"));

    public static final Target TELEFONO = Target
            .the("Telefono del beneficiario")
            .located(By.name("payee.phoneNumber"));

    public static final Target CUENTA = Target
            .the("Numero de cuenta del beneficiario")
            .located(By.name("payee.accountNumber"));

    public static final Target VERIFICAR_CUENTA = Target
            .the("Verificacion del numero de cuenta")
            .located(By.name("verifyAccount"));

    public static final Target MONTO = Target
            .the("Monto del pago")
            .located(By.name("amount"));

    public static final Target CUENTA_ORIGEN = Target
            .the("Cuenta de origen")
            .located(By.name("fromAccountId"));

    public static final Target BOTON_PAGAR = Target
            .the("Boton Send Payment")
            .located(By.cssSelector("input[value='Send Payment']"));

    public static final Target TITULO_CONFIRMACION = Target
            .the("Titulo de pago exitoso")
            .located(By.cssSelector("#billpayResult h1"));

    public static final Target MENSAJE_CONFIRMACION = Target
            .the("Mensaje de pago exitoso")
            .located(By.cssSelector("#billpayResult p:first-of-type"));

    public static final Target ERROR_CUENTAS = Target
            .the("Error de numeros de cuenta diferentes")
            .located(By.id("validationModel-verifyAccount-mismatch"));

    private PaginaPagoServicios() {
    }
}