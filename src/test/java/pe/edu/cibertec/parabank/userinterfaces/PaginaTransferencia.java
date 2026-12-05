package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaTransferencia {

    public static final Target ENLACE_TRANSFERENCIA = Target
            .the("Enlace Transfer Funds")
            .located(By.linkText("Transfer Funds"));

    public static final Target MONTO = Target
            .the("Monto de la transferencia")
            .located(By.id("amount"));

    public static final Target CUENTA_ORIGEN = Target
            .the("Selector de cuenta de origen")
            .located(By.id("fromAccountId"));

    public static final Target CUENTA_DESTINO = Target
            .the("Selector de cuenta de destino")
            .located(By.id("toAccountId"));

    public static final Target BOTON_TRANSFERIR = Target
            .the("Boton Transfer")
            .located(By.cssSelector("input[value='Transfer']"));

    public static final Target TITULO_CONFIRMACION = Target
            .the("Titulo de transferencia exitosa")
            .located(By.cssSelector("#showResult h1"));

    public static final Target MENSAJE_TRANSFERENCIA = Target
            .the("Mensaje de confirmacion de transferencia")
            .located(By.cssSelector("#showResult p:first-of-type"));

    private PaginaTransferencia() {
    }
}