package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaResumenCuentas {

    public static final Target ENLACE_RESUMEN = Target
            .the("Enlace Accounts Overview")
            .located(By.linkText("Accounts Overview"));

    public static final Target TABLA_CUENTAS = Target
            .the("Tabla de cuentas bancarias")
            .located(By.id("accountTable"));

    public static final Target CUENTA_PRINCIPAL = Target
            .the("Numero de la cuenta principal")
            .located(By.cssSelector("#accountTable tbody tr:first-child td:first-child a"));

    public static final Target SALDO_CUENTA = Target
            .the("Saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//tr[td/a[normalize-space(.)='{0}']]/td[2]");

    private PaginaResumenCuentas() {
    }
}