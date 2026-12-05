package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaAperturaCuenta {

    public static final Target ENLACE_ABRIR_CUENTA = Target
            .the("Enlace Open New Account")
            .located(By.linkText("Open New Account"));

    public static final Target TIPO_CUENTA = Target
            .the("Selector de tipo de cuenta")
            .located(By.id("type"));

    public static final Target CUENTA_ORIGEN = Target
            .the("Selector de cuenta de origen")
            .located(By.id("fromAccountId"));

    public static final Target BOTON_ABRIR_CUENTA = Target
            .the("Boton Open New Account")
            .located(By.cssSelector("input[value='Open New Account']"));

    public static final Target TITULO_CONFIRMACION = Target
            .the("Titulo de apertura exitosa")
            .located(By.cssSelector("#openAccountResult h1"));

    public static final Target NUMERO_NUEVA_CUENTA = Target
            .the("Numero de la nueva cuenta")
            .located(By.id("newAccountId"));

    private PaginaAperturaCuenta() {
    }
}