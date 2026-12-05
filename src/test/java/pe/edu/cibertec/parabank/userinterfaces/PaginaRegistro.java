package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target NOMBRE = Target
            .the("Campo nombre")
            .located(By.id("customer.firstName"));

    public static final Target APELLIDO = Target
            .the("Campo apellido")
            .located(By.id("customer.lastName"));

    public static final Target DIRECCION = Target
            .the("Campo direccion")
            .located(By.id("customer.address.street"));

    public static final Target CIUDAD = Target
            .the("Campo ciudad")
            .located(By.id("customer.address.city"));

    public static final Target ESTADO = Target
            .the("Campo estado")
            .located(By.id("customer.address.state"));

    public static final Target CODIGO_POSTAL = Target
            .the("Campo codigo postal")
            .located(By.id("customer.address.zipCode"));

    public static final Target TELEFONO = Target
            .the("Campo telefono")
            .located(By.id("customer.phoneNumber"));

    public static final Target SSN = Target
            .the("Campo seguro social")
            .located(By.id("customer.ssn"));

    public static final Target USUARIO = Target
            .the("Campo usuario")
            .located(By.id("customer.username"));

    public static final Target CLAVE = Target
            .the("Campo contraseña")
            .located(By.id("customer.password"));

    public static final Target CONFIRMACION = Target
            .the("Campo confirmacion de contraseña")
            .located(By.id("repeatedPassword"));

    public static final Target BOTON_REGISTRAR = Target
            .the("Boton Register")
            .located(By.cssSelector("input[value='Register']"));

    public static final Target TITULO_BIENVENIDA = Target
            .the("Titulo de bienvenida")
            .located(By.cssSelector("#rightPanel h1.title"));

    public static final Target MENSAJE_BIENVENIDA = Target
            .the("Mensaje de registro exitoso")
            .located(By.cssSelector("#rightPanel p"));

    public static final Target ERROR_NOMBRE = Target
            .the("Error de nombre")
            .located(By.id("customer.firstName.errors"));

    public static final Target ERROR_SSN = Target
            .the("Error de seguro social")
            .located(By.id("customer.ssn.errors"));

    public static final Target ERROR_CONFIRMACION = Target
            .the("Error de confirmacion de contraseña")
            .located(By.id("repeatedPassword.errors"));

    private PaginaRegistro() {
    }
}